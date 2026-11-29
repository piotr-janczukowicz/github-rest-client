package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProjectIterationSetting(
        String id, LocalDate startDate, int duration, GitHubProjectFormattedText title, boolean completed) {
    public GitHubProjectIterationSetting {
        requireNonNull(id, "id");
        requireNonNull(startDate, "startDate");
        requireNonNull(title, "title");
    }
}
