package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAutomationsItemRepositoryBuilder {

    private long id;
    private String owner;
    private String name;

    private GitHubListAutomationsItemRepositoryBuilder() {}

    public static GitHubListAutomationsItemRepositoryBuilder builder() {
        return new GitHubListAutomationsItemRepositoryBuilder();
    }

    public static GitHubListAutomationsItemRepositoryBuilder builder(final GitHubListAutomationsItemRepository from) {
        return new GitHubListAutomationsItemRepositoryBuilder()
                .id(from.id())
                .owner(from.owner())
                .name(from.name());
    }

    public GitHubListAutomationsItemRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubListAutomationsItemRepositoryBuilder owner(final String owner) {
        this.owner = owner;
        return this;
    }

    public GitHubListAutomationsItemRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListAutomationsItemRepository build() {
        return new GitHubListAutomationsItemRepository(id, owner, name);
    }
}
