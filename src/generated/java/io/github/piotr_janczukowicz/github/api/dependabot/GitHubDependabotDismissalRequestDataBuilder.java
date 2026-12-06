package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotDismissalRequestDataBuilder {

    private String reason;
    private String alertNumber;
    private String alertTitle;

    private GitHubDependabotDismissalRequestDataBuilder() {}

    public static GitHubDependabotDismissalRequestDataBuilder builder() {
        return new GitHubDependabotDismissalRequestDataBuilder();
    }

    public static GitHubDependabotDismissalRequestDataBuilder builder(final GitHubDependabotDismissalRequestData from) {
        return new GitHubDependabotDismissalRequestDataBuilder()
                .reason(from.reason())
                .alertNumber(from.alertNumber())
                .alertTitle(from.alertTitle());
    }

    public GitHubDependabotDismissalRequestDataBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubDependabotDismissalRequestDataBuilder alertNumber(final String alertNumber) {
        this.alertNumber = alertNumber;
        return this;
    }

    public GitHubDependabotDismissalRequestDataBuilder alertTitle(final String alertTitle) {
        this.alertTitle = alertTitle;
        return this;
    }

    public GitHubDependabotDismissalRequestData build() {
        return new GitHubDependabotDismissalRequestData(reason, alertNumber, alertTitle);
    }
}
