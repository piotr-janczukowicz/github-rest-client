package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningDismissalRequestDataBuilder {

    private String secretType;
    private String alertNumber;
    private GitHubSecretScanningDismissalRequestReason reason;

    private GitHubSecretScanningDismissalRequestDataBuilder() {}

    public static GitHubSecretScanningDismissalRequestDataBuilder builder() {
        return new GitHubSecretScanningDismissalRequestDataBuilder();
    }

    public static GitHubSecretScanningDismissalRequestDataBuilder builder(final GitHubSecretScanningDismissalRequestData from) {
        return new GitHubSecretScanningDismissalRequestDataBuilder()
                .secretType(from.secretType())
                .alertNumber(from.alertNumber())
                .reason(from.reason());
    }

    public GitHubSecretScanningDismissalRequestDataBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubSecretScanningDismissalRequestDataBuilder alertNumber(final String alertNumber) {
        this.alertNumber = alertNumber;
        return this;
    }

    public GitHubSecretScanningDismissalRequestDataBuilder reason(final GitHubSecretScanningDismissalRequestReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubSecretScanningDismissalRequestData build() {
        return new GitHubSecretScanningDismissalRequestData(secretType, alertNumber, reason);
    }
}
