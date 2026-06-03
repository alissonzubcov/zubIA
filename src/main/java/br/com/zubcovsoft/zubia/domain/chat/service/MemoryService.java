package br.com.zubcovsoft.zubia.domain.chat.service;

import br.com.zubcovsoft.zubia.domain.chat.model.Memory;
import br.com.zubcovsoft.zubia.domain.chat.repository.MemoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MemoryService {

    private final MemoryRepository repository;

    public void save(
            String userId,
            String key,
            String value
    ) {

        Memory memory =
                repository
                        .findByUserIdAndMemoryKey(
                                userId,
                                key
                        )
                        .orElse(
                                Memory.builder()
                                        .userId(userId)
                                        .memoryKey(key)
                                        .build()
                        );

        memory.setMemoryValue(value);
        memory.setCreatedAt(LocalDateTime.now());

        repository.save(memory);
    }

    public Optional<String> find(
            String userId,
            String key
    ) {

        return repository
                .findByUserIdAndMemoryKey(
                        userId,
                        key
                )
                .map(Memory::getMemoryValue);
    }

    public Map<String, String> findAll(
            String userId
    ) {

        return repository.findByUserId(userId)
                .stream()
                .collect(Collectors.toMap(
                        Memory::getMemoryKey,
                        Memory::getMemoryValue
                ));
    }
}
