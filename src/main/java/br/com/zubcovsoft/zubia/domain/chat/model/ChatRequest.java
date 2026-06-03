package br.com.zubcovsoft.zubia.domain.chat.model;

public record ChatRequest(
        String conversationId,
        String message
) {
}
