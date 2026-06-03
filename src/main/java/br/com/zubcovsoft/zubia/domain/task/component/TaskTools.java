package br.com.zubcovsoft.zubia.domain.task.component;

import br.com.zubcovsoft.zubia.domain.task.model.Task;
import br.com.zubcovsoft.zubia.domain.task.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class TaskTools {

    private final TaskService taskService;

    @Tool(description = """
    Cria um lembrete ou tarefa para o usuário.

    Use esta ferramenta sempre que o usuário pedir:
    - lembre-me
    - me lembre
    - criar tarefa
    - criar compromisso
    - agendar algo

    executionTime deve estar no formato ISO:
    2026-06-03T21:30:00
    """
    )

    public String createTask(
            String userId,
            String title,
            String executionTime
    ) {

        taskService.create(
                userId,
                title,
                LocalDateTime.parse(executionTime)
        );

        return "Tarefa criada com sucesso";
    }

    @Tool(description = "Lista tarefas do usuário")
    public List<Task> listTasks(String userId) {

        return taskService.list(userId);
    }
}