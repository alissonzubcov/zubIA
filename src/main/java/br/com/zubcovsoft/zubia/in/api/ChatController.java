package br.com.zubcovsoft.zubia.in.api;

import br.com.zubcovsoft.zubia.domain.chat.model.ChatRequest;
import br.com.zubcovsoft.zubia.domain.chat.model.ChatResponse;
import br.com.zubcovsoft.zubia.domain.chat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ChatResponse chat(
            @RequestBody ChatRequest request
    ) {

        String response =
                chatService.chat(
                        request.conversationId(),
                        request.message()
                );

        return new ChatResponse(response);
    }
}