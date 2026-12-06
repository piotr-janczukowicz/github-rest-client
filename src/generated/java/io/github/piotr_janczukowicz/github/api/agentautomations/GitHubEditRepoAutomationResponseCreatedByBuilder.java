package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEditRepoAutomationResponseCreatedByBuilder {

    private Long id;

    private GitHubEditRepoAutomationResponseCreatedByBuilder() {}

    public static GitHubEditRepoAutomationResponseCreatedByBuilder builder() {
        return new GitHubEditRepoAutomationResponseCreatedByBuilder();
    }

    public static GitHubEditRepoAutomationResponseCreatedByBuilder builder(final GitHubEditRepoAutomationResponseCreatedBy from) {
        return new GitHubEditRepoAutomationResponseCreatedByBuilder()
                .id(from.id());
    }

    public GitHubEditRepoAutomationResponseCreatedByBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubEditRepoAutomationResponseCreatedBy build() {
        return new GitHubEditRepoAutomationResponseCreatedBy(id);
    }
}
