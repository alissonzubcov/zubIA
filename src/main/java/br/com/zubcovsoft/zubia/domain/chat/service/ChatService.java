package br.com.zubcovsoft.zubia.domain.chat.service;

import br.com.zubcovsoft.zubia.domain.task.component.MemoryTools;
import br.com.zubcovsoft.zubia.domain.task.component.TaskTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(
            ChatClient.Builder builder,
            ChatMemory chatMemory,
            TaskTools taskTools,
            MemoryTools memoryTools
    ) {

        System.out.println("TaskTools carregada!");

        this.chatClient = builder
                .defaultTools(taskTools, memoryTools)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory)
                                .build()
                )
                .build();
    }

    public String chat(
            String conversationId,
            String message
    ) {

        return chatClient
                .prompt()
                .system("""
                    Você é um assistente pessoal.
                    Seja objetivo e útil.
                    Quando perguntando, você se chama Zubia.
                    Quem está implementando e desenvolvendo é a ZubcovSoft.
                """)
                .advisors(a -> a.param(
                        ChatMemory.CONVERSATION_ID,
                        conversationId
                ))
                .user(message)
                .call()
                .content();
    }
}

