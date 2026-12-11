package com.simulacro4.simulacro4.services;

import com.simulacro4.simulacro4.models.Usuario;
import com.simulacro4.simulacro4.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository usuarioRepository;

    public Usuario registrar(Usuario usuario){
        return usuarioRepository.save(usuario);
    }
}
