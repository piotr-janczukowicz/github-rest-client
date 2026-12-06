package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAlertDismissalRequestDataBuilder {

    private String reason;
    private String alertNumber;
    private String prReviewThreadId;

    private GitHubCodeScanningAlertDismissalRequestDataBuilder() {}

    public static GitHubCodeScanningAlertDismissalRequestDataBuilder builder() {
        return new GitHubCodeScanningAlertDismissalRequestDataBuilder();
    }

    public static GitHubCodeScanningAlertDismissalRequestDataBuilder builder(final GitHubCodeScanningAlertDismissalRequestData from) {
        return new GitHubCodeScanningAlertDismissalRequestDataBuilder()
                .reason(from.reason())
                .alertNumber(from.alertNumber())
                .prReviewThreadId(from.prReviewThreadId());
    }

    public GitHubCodeScanningAlertDismissalRequestDataBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestDataBuilder alertNumber(final String alertNumber) {
        this.alertNumber = alertNumber;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestDataBuilder prReviewThreadId(final String prReviewThreadId) {
        this.prReviewThreadId = prReviewThreadId;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestData build() {
        return new GitHubCodeScanningAlertDismissalRequestData(reason, alertNumber, prReviewThreadId);
    }
}
