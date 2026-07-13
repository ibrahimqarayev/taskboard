package az.ibrahim.taskboard.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LabelResponse {

    private Long id;
    private String name;
}