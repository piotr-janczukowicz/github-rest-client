package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsHostedRunnerLimitsBuilder {

    private GitHubActionsHostedRunnerLimitsPublicIps publicIps;

    private GitHubActionsHostedRunnerLimitsBuilder() {}

    public static GitHubActionsHostedRunnerLimitsBuilder builder() {
        return new GitHubActionsHostedRunnerLimitsBuilder();
    }

    public static GitHubActionsHostedRunnerLimitsBuilder builder(final GitHubActionsHostedRunnerLimits from) {
        return new GitHubActionsHostedRunnerLimitsBuilder()
                .publicIps(from.publicIps());
    }

    public GitHubActionsHostedRunnerLimitsBuilder publicIps(final GitHubActionsHostedRunnerLimitsPublicIps publicIps) {
        this.publicIps = publicIps;
        return this;
    }

    public GitHubActionsHostedRunnerLimits build() {
        return new GitHubActionsHostedRunnerLimits(publicIps);
    }
}
