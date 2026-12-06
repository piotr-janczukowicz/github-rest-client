package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepoAutomationResponseCreatedByBuilder {

    private Long id;

    private GitHubGetRepoAutomationResponseCreatedByBuilder() {}

    public static GitHubGetRepoAutomationResponseCreatedByBuilder builder() {
        return new GitHubGetRepoAutomationResponseCreatedByBuilder();
    }

    public static GitHubGetRepoAutomationResponseCreatedByBuilder builder(final GitHubGetRepoAutomationResponseCreatedBy from) {
        return new GitHubGetRepoAutomationResponseCreatedByBuilder()
                .id(from.id());
    }

    public GitHubGetRepoAutomationResponseCreatedByBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetRepoAutomationResponseCreatedBy build() {
        return new GitHubGetRepoAutomationResponseCreatedBy(id);
    }
}
