package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleDeletionBuilder {

    private GitHubRepositoryRuleDeletionType type;

    private GitHubRepositoryRuleDeletionBuilder() {}

    public static GitHubRepositoryRuleDeletionBuilder builder() {
        return new GitHubRepositoryRuleDeletionBuilder();
    }

    public static GitHubRepositoryRuleDeletionBuilder builder(final GitHubRepositoryRuleDeletion from) {
        return new GitHubRepositoryRuleDeletionBuilder()
                .type(from.type());
    }

    public GitHubRepositoryRuleDeletionBuilder type(final GitHubRepositoryRuleDeletionType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleDeletion build() {
        return new GitHubRepositoryRuleDeletion(type);
    }
}
