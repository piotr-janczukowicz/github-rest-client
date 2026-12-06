package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsHostedRunnerLimitsPublicIpsBuilder {

    private int maximum;
    private int currentUsage;

    private GitHubActionsHostedRunnerLimitsPublicIpsBuilder() {}

    public static GitHubActionsHostedRunnerLimitsPublicIpsBuilder builder() {
        return new GitHubActionsHostedRunnerLimitsPublicIpsBuilder();
    }

    public static GitHubActionsHostedRunnerLimitsPublicIpsBuilder builder(final GitHubActionsHostedRunnerLimitsPublicIps from) {
        return new GitHubActionsHostedRunnerLimitsPublicIpsBuilder()
                .maximum(from.maximum())
                .currentUsage(from.currentUsage());
    }

    public GitHubActionsHostedRunnerLimitsPublicIpsBuilder maximum(final int maximum) {
        this.maximum = maximum;
        return this;
    }

    public GitHubActionsHostedRunnerLimitsPublicIpsBuilder currentUsage(final int currentUsage) {
        this.currentUsage = currentUsage;
        return this;
    }

    public GitHubActionsHostedRunnerLimitsPublicIps build() {
        return new GitHubActionsHostedRunnerLimitsPublicIps(maximum, currentUsage);
    }
}
