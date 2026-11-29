package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateProjectViewPayload(
        String name,
        GitHubProjectViewLayout layout,
        @Nullable String filter,
        @Nullable List<Long> visibleFields,
        @Nullable List<GitHubProjectViewSort> sortBy,
        @Nullable List<Long> groupBy,
        @Nullable List<Long> verticalGroupBy) {
    public GitHubCreateProjectViewPayload {
        requireNonNull(name, "name");
        requireNonNull(layout, "layout");
        visibleFields = ListUtils.copy(visibleFields);
        sortBy = ListUtils.copy(sortBy);
        groupBy = ListUtils.copy(requireSizeAtMost(groupBy, 1, "groupBy"));
        verticalGroupBy = ListUtils.copy(requireSizeAtMost(verticalGroupBy, 1, "verticalGroupBy"));
        if (layout == GitHubProjectViewLayout.ROADMAP && visibleFields != null) {
            throw new IllegalArgumentException("visibleFields is not allowed when layout is roadmap");
        }
    }
}
