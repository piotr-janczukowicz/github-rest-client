package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationsFilterBuilder {

    private GitHubAutomationListType type;

    private GitHubListRepoAutomationsFilterBuilder() {}

    public static GitHubListRepoAutomationsFilterBuilder builder() {
        return new GitHubListRepoAutomationsFilterBuilder();
    }

    public static GitHubListRepoAutomationsFilterBuilder builder(final GitHubListRepoAutomationsFilter from) {
        return new GitHubListRepoAutomationsFilterBuilder()
                .type(from.type());
    }

    public GitHubListRepoAutomationsFilterBuilder type(final GitHubAutomationListType type) {
        this.type = type;
        return this;
    }

    public GitHubListRepoAutomationsFilter build() {
        return new GitHubListRepoAutomationsFilter(type);
    }
}
