// Dizemos em qual pasta o arquivo está.
package br.com.taskflow.repository;


// Importamos a classe Tarefa.
// É o objeto que queremos salvar no banco.
import br.com.taskflow.model.Tarefa;


// Importamos o JpaRepository.
// Ele já possui vários métodos prontos.
import org.springframework.data.jpa.repository.JpaRepository;



// Criamos uma interface chamada TarefaRepository.
// Interface é como um contrato dizendo:
// "eu sei trabalhar com tarefas no banco".
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {



    // Não precisamos escrever nada aqui.
    // O JpaRepository já cria automaticamente vários métodos.
}