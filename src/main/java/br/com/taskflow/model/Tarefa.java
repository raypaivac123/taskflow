// Dizemos em qual pasta o arquivo está.
// Pense como a pasta do computador onde o arquivo está salvo.
package br.com.taskflow.model;


// Importamos as ferramentas que fazem o Java conversar com o banco de dados.
import jakarta.persistence.*;

// Importamos o tipo de data (dia, mês e ano).
import java.time.LocalDate;


// Importamos o Lombok.
// Lombok é um ajudante que cria códigos repetidos automaticamente.
import lombok.Getter;
import lombok.Setter;



// @Entity significa:
// essa classe vai virar uma tabela no banco de dados.
// Ou seja, cada tarefa será salva no banco.
@Entity



// Lombok cria automaticamente os métodos GET.
// GET = pegar informação.
@Getter



// Lombok cria automaticamente os métodos SET.
// SET = alterar informação.
@Setter



// Aqui estamos criando o molde da tarefa.
// Pense como uma ficha que será preenchida.
public class Tarefa {



    // @Id significa:
    // este campo será o identificador único da tarefa.
    // É como o CPF da tarefa.
    @Id



    // @GeneratedValue significa:
    // o banco cria o número automaticamente.
    // Cada tarefa terá um número diferente.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    // nome da tarefa
    // exemplo:
    // "Estudar Java"
    private String titulo;



    // descrição da tarefa
    // exemplo:
    // "Estudar controllers do Spring"
    private String descricao;



    // data que a tarefa deve ser entregue
    // exemplo:
    // 2026-04-10
    private LocalDate dataEntrega;



    // prioridade da tarefa
    // pode ser:
    // alta
    // média
    // baixa
    private String prioridade;



    // status da tarefa
    // pode ser:
    // pendente
    // em andamento
    // concluída
    private String status;



    // @ManyToOne significa:
    // muitas tarefas podem pertencer a um único usuário.
    //
    // exemplo:
    // Rayssa pode ter muitas tarefas.
    @ManyToOne



    // define o nome da coluna no banco que guarda o usuário da tarefa.
    // o banco vai salvar o id do usuario aqui.
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

}