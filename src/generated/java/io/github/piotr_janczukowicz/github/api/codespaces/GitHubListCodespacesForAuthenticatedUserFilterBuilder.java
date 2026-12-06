package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListCodespacesForAuthenticatedUserFilterBuilder {

    private Long repositoryId;

    private GitHubListCodespacesForAuthenticatedUserFilterBuilder() {}

    public static GitHubListCodespacesForAuthenticatedUserFilterBuilder builder() {
        return new GitHubListCodespacesForAuthenticatedUserFilterBuilder();
    }

    public static GitHubListCodespacesForAuthenticatedUserFilterBuilder builder(final GitHubListCodespacesForAuthenticatedUserFilter from) {
        return new GitHubListCodespacesForAuthenticatedUserFilterBuilder()
                .repositoryId(from.repositoryId());
    }

    public GitHubListCodespacesForAuthenticatedUserFilterBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubListCodespacesForAuthenticatedUserFilter build() {
        return new GitHubListCodespacesForAuthenticatedUserFilter(repositoryId);
    }
}
