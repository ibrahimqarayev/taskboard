package az.ibrahim.taskboard.mapper;

import az.ibrahim.taskboard.dto.request.UpdateTaskRequest;
import az.ibrahim.taskboard.dto.response.TaskResponse;
import az.ibrahim.taskboard.entity.Task;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = LabelMapper.class)
public interface TaskMapper {

    TaskResponse toResponse(Task task);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTask(UpdateTaskRequest request, @MappingTarget Task task);
}