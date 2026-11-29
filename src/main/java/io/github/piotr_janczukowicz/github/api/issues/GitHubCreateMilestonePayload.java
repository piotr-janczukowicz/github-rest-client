package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestoneState;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateMilestonePayload(
        String title,
        @Nullable GitHubMilestoneState state,
        @Nullable String description,
        @Nullable Instant dueOn) {
    public GitHubCreateMilestonePayload {
        requireNonNull(title, "title");
    }
}
