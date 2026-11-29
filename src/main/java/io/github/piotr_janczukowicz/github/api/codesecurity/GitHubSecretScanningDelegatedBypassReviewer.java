package io.github.piotr_janczukowicz.github.api.codesecurity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSecretScanningDelegatedBypassReviewer(
        long reviewerId,
        GitHubBypassReviewerType reviewerType,
        @Nullable GitHubBypassMode mode,
        @Nullable Long securityConfigurationId) {
    public GitHubSecretScanningDelegatedBypassReviewer {
        requireNonNull(reviewerType, "reviewerType");
    }
}
