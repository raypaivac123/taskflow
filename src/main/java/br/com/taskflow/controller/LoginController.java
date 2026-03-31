// Dizemos em qual "pasta" o arquivo está.
// É como dizer em qual gaveta do armário esse código fica guardado.
package br.com.taskflow.controller;


// Estamos importando coisas que vamos usar.
// É como pegar ferramentas antes de começar um trabalho.

import br.com.taskflow.model.Usuario; // o objeto Usuario (representa a pessoa que quer entrar)
import br.com.taskflow.service.UsuarioService; // serviço que sabe verificar se o login está correto

import org.springframework.beans.factory.annotation.Autowired; // ajuda a conectar as classes automaticamente
import org.springframework.web.bind.annotation.*; // permite criar APIs (portas de entrada do sistema)

import java.util.Optional; // um tipo especial que pode ter um valor ou estar vazio



// @RestController diz que esta classe é uma API.
// Uma API é como uma portinha que outros programas podem usar para conversar com o sistema.
@RestController


// Diz que tudo que começa com "/login" será tratado aqui.
// Exemplo:
// http://localhost:8080/login
@RequestMapping("/login")


// Permite que qualquer site possa acessar essa API.
// Isso é importante quando o front-end (site) está separado do back-end (Java).
@CrossOrigin("*")



// Aqui começa a classe LoginController.
// Pense nela como o PORTEIRO do sistema.
public class LoginController {


    // O Spring vai criar automaticamente um objeto UsuarioService
    // e colocar aqui dentro.
    // É como se alguém entregasse a ferramenta pronta pra você usar.
    @Autowired
    private UsuarioService service;


    // @PostMapping significa que este método será chamado quando
    // alguém enviar dados usando POST.
    // POST é usado quando queremos ENVIAR informações.
    @PostMapping


    // Este método se chama login.
    // Ele recebe um objeto Usuario com email e senha.
    public Usuario login(

            // @RequestBody significa que os dados virão do corpo da requisição.
            // Exemplo de dados enviados:
            /*
            {
              "email": "teste@email.com",
              "senha": "123456"
            }
            */
            @RequestBody Usuario usuario

    ){

        // Aqui chamamos o service para verificar se o email e senha existem.
        // É como perguntar para o banco de dados:
        // "Esse usuário pode entrar?"
        Optional<Usuario> user = service.login(

                // pegamos o email digitado
                usuario.getEmail(),

                // pegamos a senha digitada
                usuario.getSenha()

        );


        // Se encontrou o usuário, devolve o usuário.
        // Se NÃO encontrou, devolve null (ou seja, login inválido).
        return user.orElse(null);

    }
}