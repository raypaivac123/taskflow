package br.com.taskflow.controller;

import br.com.taskflow.model.Usuario;

import br.com.taskflow.service.UsuarioService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController

@RequestMapping("/login")

@CrossOrigin("*")
public class LoginController {

    @Autowired
    private UsuarioService service;


    @PostMapping
    public Usuario login(

            @RequestBody Usuario usuario

    ){

        Optional<Usuario> user = service.login(

                usuario.getEmail(),
                usuario.getSenha()

        );


        return user.orElse(null);

    }
}