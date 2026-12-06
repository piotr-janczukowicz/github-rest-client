package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAccessibleRepositoryBuilder {

    private long id;
    private String name;
    private String fullName;

    private GitHubAccessibleRepositoryBuilder() {}

    public static GitHubAccessibleRepositoryBuilder builder() {
        return new GitHubAccessibleRepositoryBuilder();
    }

    public static GitHubAccessibleRepositoryBuilder builder(final GitHubAccessibleRepository from) {
        return new GitHubAccessibleRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName());
    }

    public GitHubAccessibleRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubAccessibleRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAccessibleRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubAccessibleRepository build() {
        return new GitHubAccessibleRepository(id, name, fullName);
    }
}
