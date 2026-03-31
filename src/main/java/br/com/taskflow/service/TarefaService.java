// Dizemos em qual pasta o arquivo está.
package br.com.taskflow.service;


// Importamos a classe Tarefa (o objeto que representa a tarefa)
import br.com.taskflow.model.Tarefa;


// Importamos o repository.
// O repository é quem conversa diretamente com o banco de dados.
import br.com.taskflow.repository.TarefaRepository;


// @Service diz ao Spring que essa classe é responsável
// pela lógica do sistema.
import org.springframework.stereotype.Service;


// Importamos o tipo LISTA.
// Lista = várias tarefas juntas.
import java.util.List;



// @Service significa:
// esta classe tem as regras de negócio.
// Ela faz o trabalho principal do sistema.
@Service
public class TarefaService {



    // Criamos uma variável chamada repository.
    // O repository sabe salvar e buscar dados no banco.
    private final TarefaRepository repository;



    // Esse é o construtor.
    // Ele recebe o repository pronto e guarda para usar.
    public TarefaService(TarefaRepository repository) {

        // guardamos o repository dentro da classe
        this.repository = repository;
    }



    // Método para listar todas as tarefas.
    // Ele retorna uma lista de tarefas.
    public List<Tarefa> listarTodas() {

        // findAll() busca todas as tarefas no banco de dados.
        return repository.findAll();
    }



    // Método para salvar uma tarefa nova.
    public Tarefa salvar(Tarefa tarefa) {

        // save() salva a tarefa no banco de dados.
        return repository.save(tarefa);
    }



    // Método para excluir uma tarefa.
    public void excluir(Long id) {

        // deleteById() apaga a tarefa pelo id.
        repository.deleteById(id);
    }



    // Método para atualizar uma tarefa existente.
    public Tarefa atualizar(Long id, Tarefa tarefaAtualizada) {



        // Procuramos a tarefa no banco usando o id.
        // Se não encontrar, o programa gera erro.
        Tarefa tarefa = repository.findById(id).orElseThrow();



        // Agora atualizamos os dados da tarefa.

        // muda o título
        tarefa.setTitulo(tarefaAtualizada.getTitulo());

        // muda a descrição
        tarefa.setDescricao(tarefaAtualizada.getDescricao());

        // muda a data de entrega
        tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());

        // muda a prioridade
        tarefa.setPrioridade(tarefaAtualizada.getPrioridade());

        // muda o status
        tarefa.setStatus(tarefaAtualizada.getStatus());

        // muda o usuário dono da tarefa
        tarefa.setUsuario(tarefaAtualizada.getUsuario());



        // salvamos novamente no banco
        return repository.save(tarefa);
    }
}