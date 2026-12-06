package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningDismissalRequestRequesterBuilder {

    private Long actorId;
    private String actorName;

    private GitHubSecretScanningDismissalRequestRequesterBuilder() {}

    public static GitHubSecretScanningDismissalRequestRequesterBuilder builder() {
        return new GitHubSecretScanningDismissalRequestRequesterBuilder();
    }

    public static GitHubSecretScanningDismissalRequestRequesterBuilder builder(final GitHubSecretScanningDismissalRequestRequester from) {
        return new GitHubSecretScanningDismissalRequestRequesterBuilder()
                .actorId(from.actorId())
                .actorName(from.actorName());
    }

    public GitHubSecretScanningDismissalRequestRequesterBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubSecretScanningDismissalRequestRequesterBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubSecretScanningDismissalRequestRequester build() {
        return new GitHubSecretScanningDismissalRequestRequester(actorId, actorName);
    }
}
