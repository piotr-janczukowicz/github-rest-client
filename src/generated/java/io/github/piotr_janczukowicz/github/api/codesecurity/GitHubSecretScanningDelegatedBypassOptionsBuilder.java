package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSecretScanningDelegatedBypassOptionsBuilder {

    private List<GitHubSecretScanningDelegatedBypassReviewer> reviewers;

    private GitHubSecretScanningDelegatedBypassOptionsBuilder() {}

    public static GitHubSecretScanningDelegatedBypassOptionsBuilder builder() {
        return new GitHubSecretScanningDelegatedBypassOptionsBuilder();
    }

    public static GitHubSecretScanningDelegatedBypassOptionsBuilder builder(final GitHubSecretScanningDelegatedBypassOptions from) {
        return new GitHubSecretScanningDelegatedBypassOptionsBuilder()
                .reviewers(from.reviewers());
    }

    public GitHubSecretScanningDelegatedBypassOptionsBuilder reviewers(final List<GitHubSecretScanningDelegatedBypassReviewer> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassOptions build() {
        return new GitHubSecretScanningDelegatedBypassOptions(reviewers);
    }
}
