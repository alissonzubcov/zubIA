package br.com.zubcovsoft.zubia.domain.task.repository;

import br.com.zubcovsoft.zubia.domain.task.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository
        extends JpaRepository<Task, UUID> {

    List<Task> findByUserId(String userId);
}
