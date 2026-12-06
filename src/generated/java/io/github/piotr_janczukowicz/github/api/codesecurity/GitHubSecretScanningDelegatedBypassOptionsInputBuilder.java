package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSecretScanningDelegatedBypassOptionsInputBuilder {

    private List<GitHubSecretScanningDelegatedBypassReviewerInput> reviewers;

    private GitHubSecretScanningDelegatedBypassOptionsInputBuilder() {}

    public static GitHubSecretScanningDelegatedBypassOptionsInputBuilder builder() {
        return new GitHubSecretScanningDelegatedBypassOptionsInputBuilder();
    }

    public static GitHubSecretScanningDelegatedBypassOptionsInputBuilder builder(final GitHubSecretScanningDelegatedBypassOptionsInput from) {
        return new GitHubSecretScanningDelegatedBypassOptionsInputBuilder()
                .reviewers(from.reviewers());
    }

    public GitHubSecretScanningDelegatedBypassOptionsInputBuilder reviewers(final List<GitHubSecretScanningDelegatedBypassReviewerInput> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassOptionsInput build() {
        return new GitHubSecretScanningDelegatedBypassOptionsInput(reviewers);
    }
}
