package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotDismissalRequestRepositoryBuilder {

    private Long id;
    private String name;
    private String fullName;

    private GitHubDependabotDismissalRequestRepositoryBuilder() {}

    public static GitHubDependabotDismissalRequestRepositoryBuilder builder() {
        return new GitHubDependabotDismissalRequestRepositoryBuilder();
    }

    public static GitHubDependabotDismissalRequestRepositoryBuilder builder(final GitHubDependabotDismissalRequestRepository from) {
        return new GitHubDependabotDismissalRequestRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName());
    }

    public GitHubDependabotDismissalRequestRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubDependabotDismissalRequestRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDependabotDismissalRequestRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubDependabotDismissalRequestRepository build() {
        return new GitHubDependabotDismissalRequestRepository(id, name, fullName);
    }
}
