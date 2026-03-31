// Dizemos em qual pasta o arquivo está.
package br.com.taskflow.service;


// Importamos a classe Usuario.
// Ela representa a pessoa que vai fazer login.
import br.com.taskflow.model.Usuario;


// Importamos o repository.
// O repository é quem conversa diretamente com o banco.
import br.com.taskflow.repository.UsuarioRepository;


// @Autowired permite que o Spring entregue automaticamente
// o repository pronto para uso.
import org.springframework.beans.factory.annotation.Autowired;


// @Service indica que essa classe contém a lógica do sistema.
import org.springframework.stereotype.Service;


// Optional é um tipo especial que pode ter um valor
// ou pode estar vazio.
import java.util.Optional;



// @Service significa:
// essa classe tem uma regra de negócio.
// Nesse caso, a regra de login.
@Service
public class UsuarioService {



    // Criamos uma variável chamada repository.
    // Ela permite buscar dados no banco.
    @Autowired
    private UsuarioRepository repository;



    // Método responsável pelo login.
    // Ele recebe email e senha digitados pelo usuário.
    public Optional<Usuario> login(

            // email digitado no login
            String email,

            // senha digitada no login
            String senha
    ) {



        // Aqui pedimos ao repository:
        // "procure um usuário com esse email e essa senha"
        return repository



                // método que busca no banco
                .findByEmailAndSenha(



                        // email informado
                        email,



                        // senha informada
                        senha
                );

    }
}