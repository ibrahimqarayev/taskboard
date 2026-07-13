package az.ibrahim.taskboard.repository;

import az.ibrahim.taskboard.entity.Task;
import az.ibrahim.taskboard.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {

    Optional<Task> findByIdAndUserIdAndDeletedFalse(Long id, Long userId);

    List<Task> findAllByDeadlineAndStatusNotAndDeletedFalse(LocalDate deadline, TaskStatus status);

    List<Task> findAllByUserIdAndStatusAndDeletedFalse(Long userId, TaskStatus status);
}