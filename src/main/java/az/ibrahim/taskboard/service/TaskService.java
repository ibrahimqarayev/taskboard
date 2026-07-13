package az.ibrahim.taskboard.service;

import az.ibrahim.taskboard.specification.TaskSpecification;
import az.ibrahim.taskboard.dto.request.CreateTaskRequest;
import az.ibrahim.taskboard.dto.request.TaskFilterRequest;
import az.ibrahim.taskboard.dto.request.UpdateTaskRequest;
import az.ibrahim.taskboard.dto.response.TaskResponse;
import az.ibrahim.taskboard.entity.Label;
import az.ibrahim.taskboard.entity.Task;
import az.ibrahim.taskboard.entity.User;
import az.ibrahim.taskboard.enums.TaskStatus;
import az.ibrahim.taskboard.exception.TaskNotFoundException;
import az.ibrahim.taskboard.mapper.TaskMapper;
import az.ibrahim.taskboard.repository.LabelRepository;
import az.ibrahim.taskboard.repository.TaskRepository;
import az.ibrahim.taskboard.security.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final LabelRepository labelRepository;
    private final TaskMapper taskMapper;
    private final SecurityUtils securityUtils;

    public TaskResponse create(CreateTaskRequest request) {

        User currentUser = securityUtils.getCurrentUser().getUser();

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .deadline(request.getDeadline())
                .status(TaskStatus.TODO)
                .user(currentUser)
                .build();

        if (request.getLabelIds() != null && !request.getLabelIds().isEmpty()) {

            List<Label> labels = labelRepository
                    .findAllByIdInAndUserIdAndDeletedFalse(
                            request.getLabelIds(),
                            currentUser.getId()
                    );

            if (labels.size() != request.getLabelIds().size()) {
                throw new TaskNotFoundException("One or more labels not found.");
            }

            task.setLabels(new HashSet<>(labels));
        }

        Task savedTask = taskRepository.save(task);

        return taskMapper.toResponse(savedTask);
    }

    public Page<TaskResponse> getAll(TaskFilterRequest filter, Pageable pageable) {

        Long currentUserId = securityUtils.getCurrentUserId();

        Specification<Task> specification = TaskSpecification.withFilters(filter, currentUserId);

        Page<Task> tasks = taskRepository.findAll(specification, pageable);

        return tasks.map(taskMapper::toResponse);
    }

    public TaskResponse getById(Long id) {

        Long currentUserId = securityUtils.getCurrentUserId();

        Task task = taskRepository
                .findByIdAndUserIdAndDeletedFalse(id, currentUserId)
                .orElseThrow(() -> new TaskNotFoundException("Task not found."));

        return taskMapper.toResponse(task);
    }

    public TaskResponse update(Long id, UpdateTaskRequest request) {

        Long currentUserId = securityUtils.getCurrentUserId();

        Task task = taskRepository
                .findByIdAndUserIdAndDeletedFalse(id, currentUserId)
                .orElseThrow(() -> new TaskNotFoundException("Task not found."));

        taskMapper.updateTask(request, task);

        if (request.getLabelIds() != null) {

            List<Label> labels = labelRepository.findAllByIdInAndUserIdAndDeletedFalse(request.getLabelIds(), currentUserId);

            if (labels.size() != request.getLabelIds().size()) {
                throw new TaskNotFoundException("One or more labels not found.");
            }

            task.setLabels(new HashSet<>(labels));
        }

        Task updatedTask = taskRepository.save(task);

        return taskMapper.toResponse(updatedTask);
    }

    public void delete(Long id) {

        Long currentUserId = securityUtils.getCurrentUserId();

        Task task = taskRepository
                .findByIdAndUserIdAndDeletedFalse(id, currentUserId)
                .orElseThrow(() -> new TaskNotFoundException("Task not found."));

        task.setDeleted(true);

        taskRepository.save(task);
    }

    public ByteArrayInputStream exportCompletedTasks() throws IOException {

        Long currentUserId = securityUtils.getCurrentUserId();

        List<Task> tasks = taskRepository
                .findAllByUserIdAndStatusAndDeletedFalse(
                        currentUserId,
                        TaskStatus.DONE
                );

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        PrintWriter writer = new PrintWriter(out);

        writer.println("Id,Title,Description,Deadline,Status");

        for (Task task : tasks) {

            writer.printf("%d,%s,%s,%s,%s%n",
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getDeadline(),
                    task.getStatus());
        }

        writer.flush();

        return new ByteArrayInputStream(out.toByteArray());
    }
}