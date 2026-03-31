// Dizemos em qual pasta o arquivo está.
package br.com.taskflow.repository;


// Importamos a classe Usuario.
// Ela representa o usuário do sistema.
import br.com.taskflow.model.Usuario;


// Importamos o JpaRepository.
// Ele já possui vários métodos prontos para usar.
import org.springframework.data.jpa.repository.JpaRepository;


// Optional significa:
// pode existir um usuário ou pode não existir.
import java.util.Optional;



// Criamos uma interface chamada UsuarioRepository.
// Interface é como um contrato que diz:
// "eu sei trabalhar com usuários no banco".
public interface UsuarioRepository

        // JpaRepository já cria vários métodos automaticamente.
        // Usuario = qual entidade vamos salvar
        // Long = tipo do id
        extends JpaRepository<Usuario, Long> {



    // Aqui criamos um método personalizado.
    // Ele busca um usuário pelo email e pela senha.
    Optional<Usuario> findByEmailAndSenha(



            // email digitado no login
            String email,



            // senha digitada no login
            String senha
    );

}