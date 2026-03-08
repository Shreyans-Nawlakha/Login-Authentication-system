package com.shreyans.authenticate.Service;

import com.shreyans.authenticate.Entity.LoginRequest;
import com.shreyans.authenticate.Entity.RegisterRequest;
import com.shreyans.authenticate.Entity.User;
import com.shreyans.authenticate.Repository.UserRepository;
import com.shreyans.authenticate.Utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
  @Autowired
  JWTUtil jwtUtil;

  @Autowired
  UserRepository userRepository;

  private PasswordEncoder encoder = new BCryptPasswordEncoder();

  public void register(RegisterRequest request) {

    User user = new User();
    user.setEmail(request.getEmail());
    user.setUsername(request.getUsername());
    user.setPassword(encoder.encode(request.getPassword()));

    userRepository.save(user);
  }

  public String login(LoginRequest request) {

    // logic to validate the user here
    Optional<User> checkUser = userRepository.findByUsername(request.getUsername());

    if (checkUser.isEmpty()) {
      return "Invalid Username, username does not exist";
    }
    User user = checkUser.get();
    if (!encoder.matches(request.getPassword(), user.getPassword())) {
      return "Invalid username and password";
    }

    return jwtUtil.generateToken(user.getUsername());
  }
}
