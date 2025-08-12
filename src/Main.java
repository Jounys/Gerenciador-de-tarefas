import controller.TaskController;
import task.Task;
import taskRepository.TaskRepository;

public class Main {
    public static void main(String[] args) {
//        TaskRepository repo = new TaskRepository();

//        repo.salvarDados("Estudar Java");
//        repo.salvarDados("Estudar Logica");
//        repo.salvarDados("Estudar Spring");

//        System.out.println(repo.buscarPorId(1).getTitle());
//        System.out.println(repo.buscarPorId(2).getTitle());
//        System.out.println(repo.buscarPorId(3).getTitle());
//        repo.deletarTarefa(2);

//        repo.findAll().forEach( i -> System.out.println(i.getTitle() + ", Id: " + i.getId()));
        new TaskController().start();

        System.out.println();

    }
}