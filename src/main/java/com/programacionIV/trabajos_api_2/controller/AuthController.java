package main.java.com.programacionIV.trabajos_api_2.controller;

import com.programacionIV.trabajos_api_2.entity.Usuario;
import com.programacionIV.trabajos_api_2.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtUtil jwtUtil = new JwtUtil();

    @PostMapping("/register")
    public String register(@RequestBody Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return "Usuario registrado";
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario) {
        return jwtUtil.generateToken(usuario.getUsername());
    }
}