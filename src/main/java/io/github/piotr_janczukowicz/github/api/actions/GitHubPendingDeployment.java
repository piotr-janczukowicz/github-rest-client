package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPendingDeployment(
        GitHubPendingDeploymentEnvironment environment,
        int waitTimer,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant waitTimerStartedAt,
        boolean currentUserCanApprove,
        List<GitHubPendingDeploymentReviewerEntry> reviewers) {
    public GitHubPendingDeployment {
        requireNonNull(environment, "environment");
        requireNonNull(reviewers, "reviewers");
    }
}
