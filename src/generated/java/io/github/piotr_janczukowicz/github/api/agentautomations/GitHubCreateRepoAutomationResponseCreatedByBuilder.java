package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRepoAutomationResponseCreatedByBuilder {

    private Long id;

    private GitHubCreateRepoAutomationResponseCreatedByBuilder() {}

    public static GitHubCreateRepoAutomationResponseCreatedByBuilder builder() {
        return new GitHubCreateRepoAutomationResponseCreatedByBuilder();
    }

    public static GitHubCreateRepoAutomationResponseCreatedByBuilder builder(final GitHubCreateRepoAutomationResponseCreatedBy from) {
        return new GitHubCreateRepoAutomationResponseCreatedByBuilder()
                .id(from.id());
    }

    public GitHubCreateRepoAutomationResponseCreatedByBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateRepoAutomationResponseCreatedBy build() {
        return new GitHubCreateRepoAutomationResponseCreatedBy(id);
    }
}
