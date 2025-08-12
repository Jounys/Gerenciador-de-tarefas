package service;

import task.Task;
import taskRepository.TaskRepository;

import java.util.List;

public class TaskService {

    TaskRepository repositorio = new TaskRepository();

    // metodo publico do tipo Task que recebe como parametro uma string
    public Task adicionarTarefa(String title){
        return repositorio.salvarDados(title);
    }

    public List<Task> listaTarefas(){
        return repositorio.findAll();
    }

    public boolean marcarComoConcluida(int id){
        Task tarefa = repositorio.buscarPorId(id);

        if (tarefa != null){
            tarefa.setCompleted(true);
            return true;
        }

        return false;
    }

    public boolean deletarTarefa(int id){
        return repositorio.deletarTarefa(id);
    }
}
