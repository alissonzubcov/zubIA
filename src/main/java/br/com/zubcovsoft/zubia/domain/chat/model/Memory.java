package br.com.zubcovsoft.zubia.domain.chat.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "memories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Memory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String userId;

    private String memoryKey;

    @Column(columnDefinition = "TEXT")
    private String memoryValue;

    private LocalDateTime createdAt;
}
