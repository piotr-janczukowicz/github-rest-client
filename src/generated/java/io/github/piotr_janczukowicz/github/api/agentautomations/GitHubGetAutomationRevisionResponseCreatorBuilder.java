package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAutomationRevisionResponseCreatorBuilder {

    private Long id;

    private GitHubGetAutomationRevisionResponseCreatorBuilder() {}

    public static GitHubGetAutomationRevisionResponseCreatorBuilder builder() {
        return new GitHubGetAutomationRevisionResponseCreatorBuilder();
    }

    public static GitHubGetAutomationRevisionResponseCreatorBuilder builder(final GitHubGetAutomationRevisionResponseCreator from) {
        return new GitHubGetAutomationRevisionResponseCreatorBuilder()
                .id(from.id());
    }

    public GitHubGetAutomationRevisionResponseCreatorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetAutomationRevisionResponseCreator build() {
        return new GitHubGetAutomationRevisionResponseCreator(id);
    }
}
