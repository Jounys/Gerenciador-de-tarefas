package taskRepository;

import task.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    List<Task> tasks = new ArrayList<>();
    int idCounter = 1;

    public Task salvarDados(String titulo){
        Task armazenarNovaTarefa = new Task(idCounter++, titulo);
        tasks.add(armazenarNovaTarefa);
        return armazenarNovaTarefa;
    }

    public boolean deletarTarefa(int id){
        return tasks.removeIf(tarefa -> tarefa.getId() == id);
    }

    public Task buscarPorId(int id){
        return tasks.stream().filter(tarefa -> tarefa.getId() == id).findFirst().orElse(null);
    }

    public List<Task> findAll(){
        return new ArrayList<>(tasks); // Retorna uma copia do da lista original
    }

}
