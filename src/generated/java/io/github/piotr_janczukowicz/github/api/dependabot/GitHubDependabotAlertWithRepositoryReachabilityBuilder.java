package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertWithRepositoryReachabilityBuilder {

    private GitHubDependabotAlertWithRepositoryReachabilityVerdict verdict;
    private GitHubDependabotAlertWithRepositoryReachabilityReason reason;

    private GitHubDependabotAlertWithRepositoryReachabilityBuilder() {}

    public static GitHubDependabotAlertWithRepositoryReachabilityBuilder builder() {
        return new GitHubDependabotAlertWithRepositoryReachabilityBuilder();
    }

    public static GitHubDependabotAlertWithRepositoryReachabilityBuilder builder(final GitHubDependabotAlertWithRepositoryReachability from) {
        return new GitHubDependabotAlertWithRepositoryReachabilityBuilder()
                .verdict(from.verdict())
                .reason(from.reason());
    }

    public GitHubDependabotAlertWithRepositoryReachabilityBuilder verdict(final GitHubDependabotAlertWithRepositoryReachabilityVerdict verdict) {
        this.verdict = verdict;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryReachabilityBuilder reason(final GitHubDependabotAlertWithRepositoryReachabilityReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryReachability build() {
        return new GitHubDependabotAlertWithRepositoryReachability(verdict, reason);
    }
}
