package com.shreyans.authenticate.Controller;

import com.shreyans.authenticate.Entity.LoginRequest;
import com.shreyans.authenticate.Entity.RegisterRequest;
import com.shreyans.authenticate.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class APIController {

  @Autowired
  AuthService authService;

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody RegisterRequest req) {

    authService.register(req);
    return ResponseEntity.ok("User Registered");
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody LoginRequest req) {

    String token = authService.login(req);

    return ResponseEntity.ok(Map.of(
            "token", token
    ));
  }
}
