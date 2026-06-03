package br.com.zubcovsoft.zubia.domain.task.service;

import br.com.zubcovsoft.zubia.domain.task.model.Task;
import br.com.zubcovsoft.zubia.domain.task.repository.TaskRepository;
import br.com.zubcovsoft.zubia.in.config.ReminderJob;
import lombok.RequiredArgsConstructor;
import org.quartz.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;
    private final Scheduler scheduler;

    public Task create(
            String userId,
            String title,
            LocalDateTime executionTime
    ) {

        Task task = Task.builder()
                .userId(userId)
                .title(title)
                .executionTime(executionTime)
                .completed(false)
                .build();

        Task savedTask = repository.save(task);

        scheduleReminder(savedTask);

        return savedTask;
    }

    public List<Task> list(String userId) {
        return repository.findByUserId(userId);
    }


    private void scheduleReminder(Task task) {

        try {

            JobDetail jobDetail = JobBuilder.newJob(ReminderJob.class)
                    .withIdentity(task.getId().toString())
                    .usingJobData("title", task.getTitle())
                    .build();

            Trigger trigger = TriggerBuilder.newTrigger()
                    .startAt(
                            Date.from(
                                    task.getExecutionTime()
                                            .atZone(ZoneId.systemDefault())
                                            .toInstant()
                            )
                    )
                    .build();

            scheduler.scheduleJob(
                    jobDetail,
                    trigger
            );

        } catch (SchedulerException e) {
            throw new RuntimeException(e);
        }
    }
}
