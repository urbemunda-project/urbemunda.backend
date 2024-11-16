package com.urbemunda;

import com.urbemunda.security.models.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {

         JwtTokenUtil jwtTokenUtil = new JwtTokenUtil();

    SpringApplication.run(BackendApplication.class, args);
    System.out.println("Server started...");
  }

}
