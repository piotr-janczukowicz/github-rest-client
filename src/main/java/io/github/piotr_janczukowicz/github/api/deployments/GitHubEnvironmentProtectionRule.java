package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubEnvironmentProtectionRule(
        long id,
        String nodeId,
        String type,
        @Nullable Integer waitTimer,
        @Nullable Boolean preventSelfReview,
        @Nullable List<GitHubEnvironmentReviewerEntry> reviewers) {
    public GitHubEnvironmentProtectionRule {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(type, "type");
    }
}
