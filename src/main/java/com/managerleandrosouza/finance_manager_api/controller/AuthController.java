package com.managerleandrosouza.finance_manager_api.controller;

import com.managerleandrosouza.finance_manager_api.dto.LoginRequest;
import com.managerleandrosouza.finance_manager_api.dto.RegistroRequest;
import com.managerleandrosouza.finance_manager_api.dto.UsuarioResponse;
import com.managerleandrosouza.finance_manager_api.model.Usuario;
import com.managerleandrosouza.finance_manager_api.security.JwtService;
import com.managerleandrosouza.finance_manager_api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponse> registrar(@RequestBody RegistroRequest request) {
        try {
            UsuarioResponse response = usuarioService.registrar(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest request) {
        try {
            Usuario usuario = usuarioService.autenticar(request);
            String token = jwtService.gerarToken(usuario.getId(), usuario.getEmail());

            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("email", usuario.getEmail());
            response.put("nome", usuario.getNome());

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
