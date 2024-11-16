package com.urbemunda.controller;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.entity.User;
import com.urbemunda.repository.UserRepository;
import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.security.models.AuthenticationRequest;
import com.urbemunda.security.models.AuthenticationResponse;
import com.urbemunda.security.models.JwtTokenUtil;
import com.urbemunda.service.serviceImpl.UserDetailsImpl;
import com.urbemunda.service.serviceImpl.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping(value = "/authenticate")
public class AuthenticateController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private  UserServiceImpl userService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtTokenUtil jwtTokenUtil;
    @Value("${google.authenticate.client_id}")
    private String clientId;


    // Autenticazione con email e password
    @PostMapping("/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody @Valid AuthenticationRequest authRequest) {

        try {

            //Verifico l'account
            this.authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));

            //Creo una oggetto della classe UserDetails
            UserDetailsImpl userDetails = this.userService.loadUserByUsername(authRequest.getEmail());

            // Creo il Token JWT
            String jwt = this.jwtTokenUtil.generateToken(userDetails);
            Long idUser = this.jwtTokenUtil.extractIdUser(jwtTokenUtil.extractEmail(jwt));
            Boolean admin = this.jwtTokenUtil.extractAdmin(jwt);
            return ResponseEntity.ok(new AuthenticationResponse(jwt,idUser, admin));

        } catch (BadCredentialsException ex) {

            ErrorRTO errorRTO = new ErrorRTO("Credenziali errate ");
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNAUTHORIZED);

        }
    }

    // Autenticazione con Google
    @PostMapping("/login/google")
    public ResponseEntity<?> createGoogleAuthenticationToken(@RequestBody String idTokenString) throws Exception {

        // Creo un oggetto verificatore dell'Id Token di Google
        GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(new NetHttpTransport(), new GsonFactory())
                .setAudience(Collections.singletonList(clientId))
                .build();

        // Verifico l'Id Token
        GoogleIdToken idToken = verifier.verify(idTokenString);

        // Se l'Id Token fornito dal RequestBody è valido, viene convertito in un oggetto GoogleIdToken,
        // altrimenti quest'ultimo è settato a null
        if (idToken == null)
            return new ResponseEntity<>(new ErrorRTO("Invalid ID token "), HttpStatus.BAD_REQUEST);

        GoogleIdToken.Payload payload = idToken.getPayload();

        // Prendo le informazioni del profilo dal payload (email, nome e cognome)
        String email = payload.getEmail();
        String name = (String) payload.get("given_name");
        String surname = (String) payload.get("family_name");

        // Logica Utente:
        // - se esiste già un utente con quell'email, vengono aggiornati il nome e il cognome;
        // - se non esiste un utente con quell'email, viene creato un nuovo utente con nome e cognome

        User user = this.userService.getUser(email);
        if (user==null){
            user = new User(null, name, surname, email, null, null);
        }else{
            user.setName(name);
            user.setSurname(surname);
        }
        this.userRepository.save(user);

        // Creato/Aggiornato l'utente, lo autentico
        UserDetailsImpl userDetails = this.userService.loadUserByUsername(email);

        // Creo il Token JWT
        String jwt = this.jwtTokenUtil.generateToken(userDetails);
        Long idUser = this.jwtTokenUtil.extractIdUser(jwtTokenUtil.extractEmail(jwt));
        Boolean admin = this.jwtTokenUtil.extractAdmin(jwt);

        return ResponseEntity.ok(new AuthenticationResponse(jwt,idUser, admin));

    }

}