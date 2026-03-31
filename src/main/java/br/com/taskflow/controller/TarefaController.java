// Dizemos em qual pasta o arquivo está guardado.
// Como dizer em qual gaveta do armário o papel fica.
package br.com.taskflow.controller;


// Importamos as coisas que vamos usar.
// É como separar o material antes de começar a atividade.

import br.com.taskflow.model.Tarefa; // objeto Tarefa (representa uma tarefa)
import br.com.taskflow.service.TarefaService; // serviço que sabe trabalhar com tarefas
import org.springframework.web.bind.annotation.*; // ferramentas para criar API

import java.util.List; // tipo especial que representa uma LISTA de coisas



// @RestController transforma essa classe em uma API.
// API = uma porta para conversar com o sistema.
@RestController


// Tudo que começa com /tarefas será controlado aqui.
// exemplo:
// http://localhost:8080/tarefas
@RequestMapping("/tarefas")


// Permite que qualquer site acesse essa API.
// Muito importante quando o site está separado do Java.
@CrossOrigin("*")



// Essa classe é como o GERENTE das tarefas.
public class TarefaController {


    // Aqui criamos uma variável chamada service.
    // Ela sabe fazer as operações com as tarefas.
    private final TarefaService service;


    // Esse é o CONSTRUTOR.
    // Ele recebe o service pronto e guarda para usar depois.
    // É como receber uma ferramenta antes de começar.
    public TarefaController(TarefaService service) {
        this.service = service;
    }



    // @GetMapping significa:
    // quando alguém quiser VER as tarefas
    // esse método será chamado.
    @GetMapping


    // Este método retorna uma LISTA de tarefas.
    public List<Tarefa> listar() {

        // chama o service para buscar todas as tarefas no banco
        return service.listarTodas();
    }



    // @PostMapping significa:
    // quando alguém quiser CRIAR uma nova tarefa
    @PostMapping


    // @RequestBody significa:
    // os dados da tarefa virão do corpo da requisição.
    public Tarefa salvar(@RequestBody Tarefa tarefa) {

        // envia a tarefa para o service salvar no banco
        return service.salvar(tarefa);
    }



    // @DeleteMapping significa:
    // quando alguém quiser APAGAR uma tarefa
    @DeleteMapping("/{id}")


    // @PathVariable significa:
    // vamos pegar o ID que veio na URL
    public void excluir(@PathVariable Long id) {

        // manda o service apagar a tarefa pelo id
        service.excluir(id);
    }



    // @PutMapping significa:
    // quando alguém quiser ATUALIZAR uma tarefa
    @PutMapping("/{id}")


    public Tarefa atualizar(

            // pega o id da tarefa que queremos atualizar
            @PathVariable Long id,

            // recebe os novos dados da tarefa
            @RequestBody Tarefa tarefa

    ) {

        // chama o service para atualizar a tarefa
        return service.atualizar(id, tarefa);
    }
}