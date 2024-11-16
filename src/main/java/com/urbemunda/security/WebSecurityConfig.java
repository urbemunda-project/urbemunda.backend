package com.urbemunda.security;

import com.urbemunda.security.filters.CorsFilterConfig;
import com.urbemunda.security.filters.JwtTokenFilter;
import com.urbemunda.service.serviceImpl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.CorsFilter;

import javax.servlet.http.HttpServletResponse;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;


@EnableWebSecurity
@EnableGlobalMethodSecurity(securedEnabled = true, jsr250Enabled = true, prePostEnabled = true)
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserServiceImpl userService;
    @Autowired
    private JwtTokenFilter jwtTokenFilter;
    @Autowired
    private CorsFilter corsFilter;
    @Autowired
    private CorsFilterConfig corsFilterConfig;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    /**
     * ----------------------------------------------< Authentication >----------------------------------------------------
     * Metodo in cui impostimo il tipo di autenticazione del utente e in base a questa scelta questo metodo tramite l'oggetto auth della classe AuthenticationManagerBuilder prende in input i parametri che gli servono per l'autenticazione
     */
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        /* 1. Il tipo del autenticazione che vogliamo utilizzare = JWT TOKEN 2. Basato sul tipo scelto scelgo i parametri di input*/

        auth.userDetailsService(userService).passwordEncoder(bCryptPasswordEncoder);    // serve a prendere il user dal nostro database
    }


    /**
     * ----------------------------------------< Authorization >--------------------------------------------------------
     * Per autorizzare che diverse API o EndPoint vengono utilizziati da due diversi USER nel nostro caso quello
     * ADMIN e NORMALE utilizziamo l'oggetto della classe HttpSecurity chiamato http che c'i lascia configurare
     * quali sono i path e le loro restrizioni applicate in base al tipo dell'utente.
     */
    @Override
    protected void configure(HttpSecurity http) throws Exception {



        // Enable CORS and disable CSRF
        http
                .cors().and().csrf().disable()
                //.addFilterBefore(corsFilter, UsernamePasswordAuthenticationFilter.class)

                // Set session management to stateless
                .sessionManagement()
                .sessionCreationPolicy(STATELESS)
                .and()

                // Set unauthorized requests exception handler
                .exceptionHandling()
                .authenticationEntryPoint((request, response, ex) -> {response.sendError(HttpServletResponse.SC_UNAUTHORIZED, ex.getMessage());})
                .and();



        // Set permissions on endpoints
        http
                .authorizeRequests()  //autorizzare le richieste

                // Our public endpoints
                .antMatchers(HttpMethod.POST, "/authenticate/**", "/users/**").permitAll()  // API free for all
                .antMatchers(HttpMethod.GET, "/users/**").permitAll()
                .antMatchers(HttpMethod.PUT, "/users/**").authenticated()
                .antMatchers(HttpMethod.DELETE, "/users/delete/**").authenticated()
                // Our endpoints Reports
                .antMatchers(HttpMethod.POST, "/reports","/cluster/**").hasAuthority("USER")
                .antMatchers(HttpMethod.PUT, "/reports/update/**").authenticated()
                .antMatchers(HttpMethod.GET, "/reports/admin/**").hasAuthority("ADMIN")
                .antMatchers(HttpMethod.GET, "/reports/user/**").hasAuthority("USER")
                .antMatchers(HttpMethod.DELETE, "/reports/delete/**").authenticated()
                // Our endpoints Cluster
                .antMatchers(HttpMethod.DELETE, "/cluster/delete/**").hasAuthority("ADMIN")
                // Our endpoints Type & size
                .antMatchers(HttpMethod.PUT,"/type/**", "/size/**").hasAuthority("ADMIN")
                .antMatchers(HttpMethod.GET, "/type/**", "/size/**").permitAll()
                // Ranking
                .antMatchers(HttpMethod.GET, "/ranking/**").permitAll()
                .anyRequest().authenticated();

        // Add JWT token filter
        http
                .addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class);



    }

    /**
     * -----------------------------------------------------------------------------------------------------------------
     */

    @Override
    @Bean
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }


    //Authentication è una interfaccia interna del Spring Security e l'oggetto di tipo Authentication è utilizzato per mantenere le credenziali prima del autenticazione è una volta che il user è autenticato mantiene the principle
    /*
    @Bean
    GrantedAuthorityDefaults grantedAuthorityDefaults() {
        return new GrantedAuthorityDefaults(""); // Remove the ROLE_ prefix
    }
    */
}


  /*
    .antMatchers("/users/**").hasAnyRole("ADMIN","USER")
    .antMatchers(HttpMethod.POST,"/reports").hasRole("USER")
    .antMatchers(HttpMethod.GET,"/reports/**","cluster/**").permitAll() //.hasAnyRole("ADMIN","USER")
    .antMatchers(HttpMethod.DELETE,"/reports/delete/**").hasRole("USER")
    .antMatchers("").hasRole(Role.USER_ADMIN)
    .antMatchers("/users/**").permitAll()
    .antMatchers("/reports/**").hasRole("USER")
    .antMatchers("/reports/**").hasAnyRole("","")
*/

