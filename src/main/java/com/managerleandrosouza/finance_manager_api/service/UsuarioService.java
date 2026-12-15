package com.managerleandrosouza.finance_manager_api.service;

import com.managerleandrosouza.finance_manager_api.dto.LoginRequest;
import com.managerleandrosouza.finance_manager_api.dto.RegistroRequest;
import com.managerleandrosouza.finance_manager_api.dto.UsuarioResponse;
import com.managerleandrosouza.finance_manager_api.model.Usuario;
import com.managerleandrosouza.finance_manager_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioResponse registrar(RegistroRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email já cadastrado");
        }

        String senhaHash = passwordEncoder.encode(request.getSenha());

        Usuario usuario = new Usuario(
            request.getNome(),
            request.getEmail(),
            senhaHash
        );

        usuario = usuarioRepository.save(usuario);

        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNome(),
            usuario.getEmail(),
            usuario.getDataCadastro()
        );
    }

    public Usuario autenticar(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(request.getSenha(), usuario.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        return usuario;
    }

    public Usuario buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }
}
