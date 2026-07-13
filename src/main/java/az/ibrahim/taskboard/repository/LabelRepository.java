package az.ibrahim.taskboard.repository;

import az.ibrahim.taskboard.entity.Label;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface LabelRepository extends JpaRepository<Label, Long> {

    Optional<Label> findByIdAndUserIdAndDeletedFalse(Long id, Long userId);

    List<Label> findAllByUserIdAndDeletedFalse(Long userId);

    boolean existsByNameAndUserIdAndDeletedFalse(String name, Long userId);

    boolean existsByNameAndUserIdAndDeletedFalseAndIdNot(String name, Long userId, Long id);

    List<Label> findAllByIdInAndUserIdAndDeletedFalse(Set<Long> labelIds, Long id);
}