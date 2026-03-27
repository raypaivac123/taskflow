package br.com.taskflow.service;

import br.com.taskflow.model.Usuario;

import br.com.taskflow.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;


    public Optional<Usuario> login(
            String email,
            String senha
    ) {

        return repository
                .findByEmailAndSenha(
                        email,
                        senha
                );

    }
}