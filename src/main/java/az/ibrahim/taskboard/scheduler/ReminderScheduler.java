package az.ibrahim.taskboard.scheduler;

import az.ibrahim.taskboard.entity.Task;
import az.ibrahim.taskboard.enums.TaskStatus;
import az.ibrahim.taskboard.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReminderScheduler {

    private final TaskRepository taskRepository;

    @Scheduled(cron = "0 0 9 * * *")
    public void remindTasks() {

        List<Task> tasks = taskRepository
                .findAllByDeadlineAndStatusNotAndDeletedFalse(
                        LocalDate.now(),
                        TaskStatus.DONE
                );

        tasks.forEach(task ->
                log.info(
                        "Reminder: Task '{}' is due today. User: {}",
                        task.getTitle(),
                        task.getUser().getEmail()
                )
        );
    }
}