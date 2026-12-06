package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSecretScanningDelegatedBypassOptionsInput(
        @Nullable List<GitHubSecretScanningDelegatedBypassReviewerInput> reviewers) {
    public GitHubSecretScanningDelegatedBypassOptionsInput {
        reviewers = ListUtils.copy(reviewers);
    }
}
