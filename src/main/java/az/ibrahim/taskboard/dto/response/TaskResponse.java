package az.ibrahim.taskboard.dto.response;

import az.ibrahim.taskboard.enums.TaskStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDate deadline;
    private Set<LabelResponse> labels;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}