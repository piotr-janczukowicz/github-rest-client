package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProjectFieldIterationConfiguration(
        LocalDate startDate,
        int duration,
        @Nullable List<GitHubProjectFieldIterationConfigurationIteration> iterations) {
    public GitHubProjectFieldIterationConfiguration {
        requireNonNull(startDate, "startDate");
        iterations = ListUtils.copy(iterations);
    }
}
