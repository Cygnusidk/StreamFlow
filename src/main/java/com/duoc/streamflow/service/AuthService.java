package com.duoc.streamflow.service;

import com.duoc.streamflow.model.entity.UsuarioEntity;
import com.duoc.streamflow.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service

public class AuthService {
    @Autowired
    private UsuarioRepository repository;

    public UsuarioEntity registrarUsuario(UsuarioEntity usuario) {
        log.info("Intentando registrar nuevo usuario con email: {}", usuario.getEmail());

        if (repository.findByEmail(usuario.getEmail()).isPresent()) {
            log.error("El email {} ya está registrado", usuario.getEmail());
            throw new RuntimeException("El email ya se encuentra en uso");
        }

        usuario.setActivo(true);
        return repository.save(usuario);
    }

    public UsuarioEntity obtenerUsuarioPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public List<UsuarioEntity> obtenerTodosLosUsuarios() {
        return repository.findAll();
    }
}
