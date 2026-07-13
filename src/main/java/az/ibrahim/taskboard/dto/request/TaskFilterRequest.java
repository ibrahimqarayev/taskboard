package az.ibrahim.taskboard.dto.request;

import az.ibrahim.taskboard.enums.TaskStatus;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskFilterRequest {

    private TaskStatus status;

    private Long labelId;

    private LocalDate deadlineFrom;

    private LocalDate deadlineTo;

    @Size(max = 255, message = "Keyword must not exceed 255 characters.")
    private String keyword;
}