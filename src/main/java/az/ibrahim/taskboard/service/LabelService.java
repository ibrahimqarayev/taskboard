package az.ibrahim.taskboard.service;

import az.ibrahim.taskboard.dto.request.CreateLabelRequest;
import az.ibrahim.taskboard.dto.request.UpdateLabelRequest;
import az.ibrahim.taskboard.dto.response.LabelResponse;
import az.ibrahim.taskboard.entity.Label;
import az.ibrahim.taskboard.entity.User;
import az.ibrahim.taskboard.exception.LabelAlreadyExistsException;
import az.ibrahim.taskboard.exception.LabelNotFoundException;
import az.ibrahim.taskboard.mapper.LabelMapper;
import az.ibrahim.taskboard.repository.LabelRepository;
import az.ibrahim.taskboard.security.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LabelService {
    private final LabelRepository labelRepository;
    private final LabelMapper labelMapper;
    private final SecurityUtils securityUtils;

    public LabelResponse create(CreateLabelRequest request) {

        User currentUser = securityUtils.getCurrentUser().getUser();

        if (labelRepository.existsByNameAndUserIdAndDeletedFalse(request.getName(), currentUser.getId())) {
            throw new LabelAlreadyExistsException("A label with this name already exists.");
        }

        Label label = labelMapper.toEntity(request);
        label.setUser(currentUser);

        Label savedLabel = labelRepository.save(label);

        return labelMapper.toResponse(savedLabel);
    }

    public List<LabelResponse> getAll() {
        List<Label> labels = labelRepository.findAllByUserIdAndDeletedFalse(securityUtils.getCurrentUserId());
        return labelMapper.toResponseList(labels);
    }

    public LabelResponse getById(Long id) {
        return labelMapper.toResponse(getUserLabel(id));
    }

    public LabelResponse update(Long id, UpdateLabelRequest request) {
        Label label = getUserLabel(id);
        boolean labelExists = labelRepository
                .existsByNameAndUserIdAndDeletedFalseAndIdNot(request.getName(), securityUtils.getCurrentUserId(), id);

        if (labelExists) {
            throw new LabelAlreadyExistsException("A label with this name already exists.");
        }

        labelMapper.updateLabel(request, label);
        return labelMapper.toResponse(label);
    }

    public void delete(Long id) {
        Label label = getUserLabel(id);
        label.setDeleted(true);
    }

    private Label getUserLabel(Long id) {
        return labelRepository.findByIdAndUserIdAndDeletedFalse(id, securityUtils.getCurrentUserId())
                .orElseThrow(() -> new LabelNotFoundException("Label not found."));
    }
}
