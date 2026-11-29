package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateOrUpdateEnvironmentPayload(
        @Nullable Integer waitTimer,
        @Nullable Boolean preventSelfReview,
        @Nullable OptionalNull<List<GitHubCreateOrUpdateEnvironmentReviewerPayload>> reviewers,
        @Nullable OptionalNull<GitHubDeploymentBranchPolicySettings> deploymentBranchPolicy) {
    public GitHubCreateOrUpdateEnvironmentPayload {
        requireBetween(waitTimer, 0, 43_200, "waitTimer");
        if (reviewers != null && reviewers.value() != null) {
            reviewers = OptionalNull.of(
                    ListUtils.copyOf(requireSizeAtMost(reviewers.value(), 6, "reviewers"), "reviewers"));
        }
    }
}
