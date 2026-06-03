package br.com.zubcovsoft.zubia.domain.chat.repository;

import br.com.zubcovsoft.zubia.domain.chat.model.Memory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MemoryRepository
        extends JpaRepository<Memory, UUID> {

    List<Memory> findByUserId(String userId);

    Optional<Memory> findByUserIdAndMemoryKey(
            String userId,
            String memoryKey
    );
}
