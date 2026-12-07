package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDetachAutomationTagFilterBuilder {

    private String expectedTagMembershipVersion;

    private GitHubDetachAutomationTagFilterBuilder() {}

    public static GitHubDetachAutomationTagFilterBuilder builder() {
        return new GitHubDetachAutomationTagFilterBuilder();
    }

    public static GitHubDetachAutomationTagFilterBuilder builder(final GitHubDetachAutomationTagFilter from) {
        return new GitHubDetachAutomationTagFilterBuilder()
                .expectedTagMembershipVersion(from.expectedTagMembershipVersion());
    }

    public GitHubDetachAutomationTagFilterBuilder expectedTagMembershipVersion(final String expectedTagMembershipVersion) {
        this.expectedTagMembershipVersion = expectedTagMembershipVersion;
        return this;
    }

    public GitHubDetachAutomationTagFilter build() {
        return new GitHubDetachAutomationTagFilter(expectedTagMembershipVersion);
    }
}
