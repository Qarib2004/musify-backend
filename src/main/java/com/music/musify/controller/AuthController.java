package com.music.musify.controller;


import com.music.musify.document.User;
import com.music.musify.dto.AuthRequest;
import com.music.musify.dto.AuthResponse;
import com.music.musify.dto.RegisterRequest;
import com.music.musify.dto.UserResponse;
import com.music.musify.service.AppUserDetailsService;
import com.music.musify.service.UserService;
import com.music.musify.utils.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {





    private final UserService userService;


    private final AuthenticationManager authenticationManager;
    private final AppUserDetailsService userDetailsService;
    private final JwtUtil  jwtUtil;

    public AuthController(UserService userService, AuthenticationManager authenticationManager,AppUserDetailsService userDetailsService,JwtUtil jwtUtil) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
         try{
             authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword()));


           UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
           User existingUser = userService.findByEmail(request.getEmail());

           String token = jwtUtil.generateToken(userDetails,existingUser.getRole().name());



             return  ResponseEntity.ok(new AuthResponse(token,request.getEmail(),existingUser.getRole().name()));
         }catch (BadCredentialsException e){
             return  ResponseEntity.badRequest().body("Email/Password is incorrect");
         }catch (Exception e){
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
         }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request){
         try{
             UserResponse response = userService.registerUser(request);
             return ResponseEntity.ok(response);
         }catch (RuntimeException e){
              return  ResponseEntity.badRequest().body(e.getMessage());
         }catch (Exception e){
             return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
         }
    }


}
