package az.ibrahim.taskboard.controller;

import az.ibrahim.taskboard.dto.request.CreateLabelRequest;
import az.ibrahim.taskboard.dto.request.UpdateLabelRequest;
import az.ibrahim.taskboard.dto.response.LabelResponse;
import az.ibrahim.taskboard.service.LabelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/labels")
@RequiredArgsConstructor
@Tag(name = "Labels", description = "Endpoints for managing user labels")
public class LabelController {
    private final LabelService labelService;

    @PostMapping
    @Operation(
            summary = "Create a new label",
            description = "Creates a label for the authenticated user"
    )
    public ResponseEntity<LabelResponse> create(@Valid @RequestBody CreateLabelRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(labelService.create(request));
    }

    @GetMapping
    @Operation(
            summary = "Get all labels",
            description = "Returns all labels belonging to the authenticated user"
    )
    public ResponseEntity<List<LabelResponse>> getAll() {
        return ResponseEntity.ok(labelService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get label by id",
            description = "Returns a specific label owned by the authenticated user"
    )
    public ResponseEntity<LabelResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(labelService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update label",
            description = "Updates an existing label owned by the authenticated user"
    )
    public ResponseEntity<LabelResponse> update(@PathVariable Long id, @Valid @RequestBody UpdateLabelRequest request) {
        return ResponseEntity.ok(labelService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete label",
            description = "Soft deletes a label owned by the authenticated user"
    )
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        labelService.delete(id);
        return ResponseEntity.noContent().build();
    }
}