package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationsAutomationCreatedByBuilder {

    private Long id;

    private GitHubListRepoAutomationsAutomationCreatedByBuilder() {}

    public static GitHubListRepoAutomationsAutomationCreatedByBuilder builder() {
        return new GitHubListRepoAutomationsAutomationCreatedByBuilder();
    }

    public static GitHubListRepoAutomationsAutomationCreatedByBuilder builder(final GitHubListRepoAutomationsAutomationCreatedBy from) {
        return new GitHubListRepoAutomationsAutomationCreatedByBuilder()
                .id(from.id());
    }

    public GitHubListRepoAutomationsAutomationCreatedByBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationsAutomationCreatedBy build() {
        return new GitHubListRepoAutomationsAutomationCreatedBy(id);
    }
}
