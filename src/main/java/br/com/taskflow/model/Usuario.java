// Dizemos em qual pasta o arquivo está.
// Pense como a pasta onde guardamos o arquivo.
package br.com.taskflow.model;


// Importamos as ferramentas que permitem
// salvar objetos no banco de dados.
import jakarta.persistence.*;


// Importamos o Lombok.
// Ele cria automaticamente os getters e setters.
import lombok.Getter;
import lombok.Setter;



// @Entity significa:
// essa classe vai virar uma tabela no banco de dados.
@Entity



// Lombok cria automaticamente os métodos GET.
// GET = pegar informação.
@Getter



// Lombok cria automaticamente os métodos SET.
// SET = alterar informação.
@Setter



// Aqui criamos o molde do usuário.
// Pense como uma ficha de cadastro.
public class Usuario {



    // @Id significa:
    // este campo é o identificador único do usuário.
    // É como o CPF da pessoa.
    @Id



    // @GeneratedValue significa:
    // o banco cria o número automaticamente.
    // cada usuário terá um id diferente.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    // email do usuário
    // exemplo:
    // rayssa@email.com
    private String email;



    // senha do usuário
    // exemplo:
    // 123456
    private String senha;

}