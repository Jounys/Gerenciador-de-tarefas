package controller;

import service.TaskService;
import task.Task;

import java.util.List;
import java.util.Scanner;

public class TaskController {
    private final Scanner input = new Scanner(System.in);
    private final TaskService servico = new TaskService();

    public void start(){
        int option;

        do {
            mostarMenu();
            option = Integer.parseInt(input.nextLine());
            switch (option){
                case 1 -> addTarefa();
                case 2 -> listarTarefa();
                case 3 -> marcarTarefa();
                case 4 -> deletarTarefa();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }

        } while(option != 0);
    }

    private void mostarMenu(){
        String menu = """
                \n===TO-DO-LIST===
                1. Adicionar tarefa.
                2. Lista de tarefas.
                3. Marcar como concluída.
                4. Deletar tarefa.
                0. Sair.
                Escolha uma opção: 
                """;
        System.out.println(menu);
    }

    private void addTarefa(){
        System.out.println("Digite o titulo da tarefa: ");
        String titulo = input.nextLine();
        Task tarefa = servico.adicionarTarefa(titulo);
        System.out.println("Tafera adicionada: " + tarefa);
    }

    private void listarTarefa(){
        List<Task> tarefas =servico.listaTarefas();

        if (tarefas.isEmpty()){
            System.out.println("Nenhuma tarefa encontrada.");
        } else {
            tarefas.forEach(System.out::println);
        }
    }

    private void marcarTarefa(){
        System.out.println("Digite o ID da tarefa: ");
        int id = Integer.parseInt(input.nextLine());
        if (servico.marcarComoConcluida(id)){
            System.out.println("Tarefa marcada como concluída.");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }

    private void deletarTarefa(){
        System.out.println("Digite o ID da tarefa a ser excluida: ");
        int id = Integer.parseInt(input.nextLine());
        if (servico.deletarTarefa(id)){
            System.out.println("Tarefa excluida.");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }

}
