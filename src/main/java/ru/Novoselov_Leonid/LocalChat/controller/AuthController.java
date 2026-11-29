package ru.Novoselov_Leonid.LocalChat.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.Novoselov_Leonid.LocalChat.dto.auth.AuthResponse;
import ru.Novoselov_Leonid.LocalChat.dto.auth.LoginRequest;
import ru.Novoselov_Leonid.LocalChat.dto.auth.RegisterRequest;
import ru.Novoselov_Leonid.LocalChat.entity.User;
import ru.Novoselov_Leonid.LocalChat.security.JwtService;
import ru.Novoselov_Leonid.LocalChat.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager,
                          UserService userService,
                          UserDetailsService userDetailsService,
                          JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        userService.createUser(request.login(), request.password(), request.nick());
        return buildAuthResponse(request.login());
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.login(), request.password())
        );
        return buildAuthResponse(request.login());
    }

    private ResponseEntity<AuthResponse> buildAuthResponse(String login) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(login);
        String token = jwtService.generateToken(userDetails);
        User user = userService.findByLogin(login);

        return ResponseEntity.ok(new AuthResponse(
                token,
                user.getId(),
                user.getLogin(),
                user.getNick(),
                user.getRole().name()
        ));
    }
}
