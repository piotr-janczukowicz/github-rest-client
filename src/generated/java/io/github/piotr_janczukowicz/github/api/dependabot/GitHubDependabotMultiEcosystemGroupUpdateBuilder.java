package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDependabotMultiEcosystemGroupUpdateBuilder {

    private String multiEcosystemGroup;
    private List<GitHubDependabotUpdateJob> jobs;

    private GitHubDependabotMultiEcosystemGroupUpdateBuilder() {}

    public static GitHubDependabotMultiEcosystemGroupUpdateBuilder builder() {
        return new GitHubDependabotMultiEcosystemGroupUpdateBuilder();
    }

    public static GitHubDependabotMultiEcosystemGroupUpdateBuilder builder(final GitHubDependabotMultiEcosystemGroupUpdate from) {
        return new GitHubDependabotMultiEcosystemGroupUpdateBuilder()
                .multiEcosystemGroup(from.multiEcosystemGroup())
                .jobs(from.jobs());
    }

    public GitHubDependabotMultiEcosystemGroupUpdateBuilder multiEcosystemGroup(final String multiEcosystemGroup) {
        this.multiEcosystemGroup = multiEcosystemGroup;
        return this;
    }

    public GitHubDependabotMultiEcosystemGroupUpdateBuilder jobs(final List<GitHubDependabotUpdateJob> jobs) {
        this.jobs = jobs;
        return this;
    }

    public GitHubDependabotMultiEcosystemGroupUpdate build() {
        return new GitHubDependabotMultiEcosystemGroupUpdate(multiEcosystemGroup, jobs);
    }
}
