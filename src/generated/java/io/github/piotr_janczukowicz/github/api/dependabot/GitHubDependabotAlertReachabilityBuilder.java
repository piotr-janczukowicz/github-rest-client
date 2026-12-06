package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertReachabilityBuilder {

    private GitHubDependabotAlertReachabilityVerdict verdict;
    private GitHubDependabotAlertReachabilityReason reason;

    private GitHubDependabotAlertReachabilityBuilder() {}

    public static GitHubDependabotAlertReachabilityBuilder builder() {
        return new GitHubDependabotAlertReachabilityBuilder();
    }

    public static GitHubDependabotAlertReachabilityBuilder builder(final GitHubDependabotAlertReachability from) {
        return new GitHubDependabotAlertReachabilityBuilder()
                .verdict(from.verdict())
                .reason(from.reason());
    }

    public GitHubDependabotAlertReachabilityBuilder verdict(final GitHubDependabotAlertReachabilityVerdict verdict) {
        this.verdict = verdict;
        return this;
    }

    public GitHubDependabotAlertReachabilityBuilder reason(final GitHubDependabotAlertReachabilityReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubDependabotAlertReachability build() {
        return new GitHubDependabotAlertReachability(verdict, reason);
    }
}
