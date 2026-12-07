package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteRepoAutomationTagFilterBuilder {

    private String expectedTagVersion;

    private GitHubDeleteRepoAutomationTagFilterBuilder() {}

    public static GitHubDeleteRepoAutomationTagFilterBuilder builder() {
        return new GitHubDeleteRepoAutomationTagFilterBuilder();
    }

    public static GitHubDeleteRepoAutomationTagFilterBuilder builder(final GitHubDeleteRepoAutomationTagFilter from) {
        return new GitHubDeleteRepoAutomationTagFilterBuilder()
                .expectedTagVersion(from.expectedTagVersion());
    }

    public GitHubDeleteRepoAutomationTagFilterBuilder expectedTagVersion(final String expectedTagVersion) {
        this.expectedTagVersion = expectedTagVersion;
        return this;
    }

    public GitHubDeleteRepoAutomationTagFilter build() {
        return new GitHubDeleteRepoAutomationTagFilter(expectedTagVersion);
    }
}
