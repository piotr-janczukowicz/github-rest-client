package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubJobStep(
        GitHubJobStepStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String conclusion,
        String name,
        int number,
        @Nullable Instant startedAt,
        @Nullable Instant completedAt) {
    public GitHubJobStep {
        requireNonNull(status, "status");
        requireNonNull(name, "name");
    }
}
