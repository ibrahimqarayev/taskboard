package az.ibrahim.taskboard.mapper;

import az.ibrahim.taskboard.dto.request.CreateLabelRequest;
import az.ibrahim.taskboard.dto.request.UpdateLabelRequest;
import az.ibrahim.taskboard.dto.response.LabelResponse;
import az.ibrahim.taskboard.entity.Label;
import org.mapstruct.*;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface LabelMapper {

    Label toEntity(CreateLabelRequest request);

    LabelResponse toResponse(Label label);

    List<LabelResponse> toResponseList(List<Label> labels);

    Set<LabelResponse> toResponseSet(Set<Label> labels);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateLabel(UpdateLabelRequest request, @MappingTarget Label label);
}