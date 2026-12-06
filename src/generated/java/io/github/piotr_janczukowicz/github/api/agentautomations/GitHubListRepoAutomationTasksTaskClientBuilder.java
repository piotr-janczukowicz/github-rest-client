package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskClientBuilder {

    private String integrationId;
    private String slug;
    private boolean creator;

    private GitHubListRepoAutomationTasksTaskClientBuilder() {}

    public static GitHubListRepoAutomationTasksTaskClientBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskClientBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskClientBuilder builder(final GitHubListRepoAutomationTasksTaskClient from) {
        return new GitHubListRepoAutomationTasksTaskClientBuilder()
                .integrationId(from.integrationId())
                .slug(from.slug())
                .creator(from.creator());
    }

    public GitHubListRepoAutomationTasksTaskClientBuilder integrationId(final String integrationId) {
        this.integrationId = integrationId;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskClientBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskClientBuilder creator(final boolean creator) {
        this.creator = creator;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskClient build() {
        return new GitHubListRepoAutomationTasksTaskClient(integrationId, slug, creator);
    }
}
