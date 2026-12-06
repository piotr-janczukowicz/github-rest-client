package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningBypassRequestRequesterBuilder {

    private Long actorId;
    private String actorName;

    private GitHubSecretScanningBypassRequestRequesterBuilder() {}

    public static GitHubSecretScanningBypassRequestRequesterBuilder builder() {
        return new GitHubSecretScanningBypassRequestRequesterBuilder();
    }

    public static GitHubSecretScanningBypassRequestRequesterBuilder builder(final GitHubSecretScanningBypassRequestRequester from) {
        return new GitHubSecretScanningBypassRequestRequesterBuilder()
                .actorId(from.actorId())
                .actorName(from.actorName());
    }

    public GitHubSecretScanningBypassRequestRequesterBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubSecretScanningBypassRequestRequesterBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubSecretScanningBypassRequestRequester build() {
        return new GitHubSecretScanningBypassRequestRequester(actorId, actorName);
    }
}
