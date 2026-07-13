package az.ibrahim.taskboard.specification;

import az.ibrahim.taskboard.dto.request.TaskFilterRequest;
import az.ibrahim.taskboard.entity.Label;
import az.ibrahim.taskboard.entity.Task;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public final class TaskSpecification {

    private TaskSpecification() {
    }

    public static Specification<Task> withFilters(
            TaskFilterRequest filter,
            Long userId) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("user").get("id"), userId));

            predicates.add(cb.isFalse(root.get("deleted")));

            if (filter.getStatus() != null) {
                predicates.add(
                        cb.equal(root.get("status"), filter.getStatus())
                );
            }

            if (filter.getDeadlineFrom() != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("deadline"),
                                filter.getDeadlineFrom()
                        )
                );
            }

            if (filter.getDeadlineTo() != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("deadline"),
                                filter.getDeadlineTo()
                        )
                );
            }

            if (StringUtils.hasText(filter.getKeyword())) {

                String keyword =
                        "%" + filter.getKeyword().toLowerCase() + "%";

                predicates.add(
                        cb.or(
                                cb.like(
                                        cb.lower(root.get("title")),
                                        keyword
                                ),
                                cb.like(
                                        cb.lower(root.get("description")),
                                        keyword
                                )
                        )
                );
            }

            if (filter.getLabelId() != null) {

                Join<Task, Label> labels =
                        root.join("labels");

                predicates.add(
                        cb.equal(labels.get("id"), filter.getLabelId())
                );

                query.distinct(true);
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}