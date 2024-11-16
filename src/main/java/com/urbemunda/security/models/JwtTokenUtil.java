package com.urbemunda.security.models;

import com.urbemunda.service.serviceImpl.UserDetailsImpl;
import com.urbemunda.service.serviceImpl.UserServiceImpl;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@NoArgsConstructor
@Service
public class JwtTokenUtil {

    @Autowired
    private UserServiceImpl userService;



    //private final String SECRET_KEY = "jwt.private.key";
    private final String SECRET_KEY = String.valueOf(new File("../../private.key"));

    public String getSECRET_KEY() {
        return SECRET_KEY;
    }


    //  METODI extract id user con email
   public Long extractIdUser(String email) {
        return this.userService.getIdUser(email);
    }

    /* NEW METODO PER ESTRARRE L'Id user
    public Long extractIdUser(String token) {
        //return this.userService.getIdUser(email);
        int idUser = (Integer) extractAllClaims(token).get("idUser");
        //return Long.parseLong(String.valueOf(extractAllClaims(token).get("idUser")))
        return Long.parseLong(String.valueOf(idUser));
    }*/


    public boolean extractAdmin(String token){
        return (boolean)extractAllClaims(token).get("Admin");
    }




    public String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }


    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }


    private Claims extractAllClaims(String token) {
        return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }


    // Metodo che creaun JWT prendendo un user
    public String generateToken(UserDetailsImpl userDetails) {
        Map<String, Object> claims = new HashMap<>();
       claims.put("idUser",userDetails.getIdUser());  /** NON SERVE PIU*/
       claims.put("Admin",userDetails.isAdmin());


        Map<String,Object> header_token = new HashMap<>();
        header_token.put("typ","JWT");

        //claims.put("Roles",userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList())); // UTILIZZATO SE ABBIAMO UNA LISTA DI USER ROLES
        //claims.put("Roles",userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(joining(" ")));
        return createToken(claims,header_token, userDetails.getUsername());
    }


    private String createToken(Map<String, Object> claims,Map<String,Object> header_token, String subject) {
        return Jwts.builder().setClaims(claims).setHeader(header_token).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 180 * 60 * 10 * 1000))  // current time + 3600sec =  current time + 1Hour
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY).compact();
    }


    public Boolean validateToken(String token, UserDetails userDetails) {
        final String email = extractEmail(token);
        return (email.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
}