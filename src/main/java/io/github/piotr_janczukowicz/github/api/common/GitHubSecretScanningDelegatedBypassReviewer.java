package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSecretScanningDelegatedBypassReviewer(
        long reviewerId,
        GitHubSecretScanningBypassReviewerType reviewerType,
        @Nullable GitHubSecretScanningDelegatedBypassMode mode) {
    public GitHubSecretScanningDelegatedBypassReviewer {
        requireNonNull(reviewerType, "reviewerType");
    }
}
