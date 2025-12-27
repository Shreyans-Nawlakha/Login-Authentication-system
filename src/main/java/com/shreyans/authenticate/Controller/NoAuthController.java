package com.shreyans.authenticate.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/noauth")
public class NoAuthController {

   @GetMapping("/health")
   public String health() {
      return "{\"status\":\"UP\"}";
   }
}
