package az.ibrahim.taskboard.controller;

import az.ibrahim.taskboard.dto.request.CreateTaskRequest;
import az.ibrahim.taskboard.dto.request.TaskFilterRequest;
import az.ibrahim.taskboard.dto.request.UpdateTaskRequest;
import az.ibrahim.taskboard.dto.response.TaskResponse;
import az.ibrahim.taskboard.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tasks")
@Tag(name = "Tasks", description = "Endpoints for managing user tasks")
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    @Operation(
            summary = "Create a new task",
            description = "Creates a task for the authenticated user"
    )
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody CreateTaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.create(request));
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get task by id",
            description = "Returns a specific task owned by the authenticated user"
    )
    public ResponseEntity<TaskResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getById(id));
    }

    @GetMapping
    @Operation(
            summary = "Get tasks",
            description = "Returns paginated and filtered tasks of the authenticated user"
    )
    public ResponseEntity<Page<TaskResponse>> getAll(
            @ModelAttribute TaskFilterRequest filter,
            @PageableDefault(
                    size = 10,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC)
                    Pageable pageable) {
        return ResponseEntity.ok(taskService.getAll(filter, pageable));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update task",
            description = "Updates an existing task owned by the authenticated user"
    )
    public ResponseEntity<TaskResponse> update(@PathVariable Long id, @Valid @RequestBody UpdateTaskRequest request) {
        return ResponseEntity.ok(taskService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete task",
            description = "Soft deletes a task owned by the authenticated user"
    )
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/export")
    @Operation(
            summary = "Export completed tasks",
            description = "Exports completed tasks as a CSV file"
    )
    public ResponseEntity<InputStreamResource> exportCompletedTasks() throws IOException {
        InputStreamResource resource = new InputStreamResource(taskService.exportCompletedTasks());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=completed_tasks.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);
    }
}
