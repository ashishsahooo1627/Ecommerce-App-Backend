package com.example.Ecommerce_Demo.Controller;

import com.example.Ecommerce_Demo.Model.User;
import com.example.Ecommerce_Demo.Service.UserService;
import com.example.Ecommerce_Demo.Utility.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    public AuthController(AuthenticationManager authManager, JwtUtil jwtUtil, UserService userService) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword())
            );
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("Invalid credentials");
        }

        final String token = jwtUtil.generateToken(user.getEmail());
        return ResponseEntity.ok(token);
    }
}
