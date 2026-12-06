package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAlertDismissalRequestRequesterBuilder {

    private Long actorId;
    private String actorName;

    private GitHubCodeScanningAlertDismissalRequestRequesterBuilder() {}

    public static GitHubCodeScanningAlertDismissalRequestRequesterBuilder builder() {
        return new GitHubCodeScanningAlertDismissalRequestRequesterBuilder();
    }

    public static GitHubCodeScanningAlertDismissalRequestRequesterBuilder builder(final GitHubCodeScanningAlertDismissalRequestRequester from) {
        return new GitHubCodeScanningAlertDismissalRequestRequesterBuilder()
                .actorId(from.actorId())
                .actorName(from.actorName());
    }

    public GitHubCodeScanningAlertDismissalRequestRequesterBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestRequesterBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestRequester build() {
        return new GitHubCodeScanningAlertDismissalRequestRequester(actorId, actorName);
    }
}
