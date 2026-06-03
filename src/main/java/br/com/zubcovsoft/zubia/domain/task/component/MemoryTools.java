package br.com.zubcovsoft.zubia.domain.task.component;

import br.com.zubcovsoft.zubia.domain.chat.service.MemoryService;
import br.com.zubcovsoft.zubia.domain.task.model.Task;
import br.com.zubcovsoft.zubia.domain.task.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class MemoryTools {

    private final MemoryService memoryService;

    @Tool(
            description =
                    "Salva uma informação importante do usuário"
    )
    public String remember(
            String userId,
            String key,
            String value
    ) {

        memoryService.save(
                userId,
                key,
                value
        );

        return "Memória salva";
    }

    @Tool(
            description =
                    "Busca informações conhecidas do usuário"
    )
    public Map<String, String> recall(
            String userId
    ) {

        return memoryService.findAll(userId);
    }
}