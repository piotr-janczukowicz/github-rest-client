package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddProjectItemPayloadBuilder {

    private GitHubProjectItemContentType type;
    private Long id;
    private String owner;
    private String repo;
    private Integer number;

    private GitHubAddProjectItemPayloadBuilder() {}

    public static GitHubAddProjectItemPayloadBuilder builder() {
        return new GitHubAddProjectItemPayloadBuilder();
    }

    public static GitHubAddProjectItemPayloadBuilder builder(final GitHubAddProjectItemPayload from) {
        return new GitHubAddProjectItemPayloadBuilder()
                .type(from.type())
                .id(from.id())
                .owner(from.owner())
                .repo(from.repo())
                .number(from.number());
    }

    public GitHubAddProjectItemPayloadBuilder type(final GitHubProjectItemContentType type) {
        this.type = type;
        return this;
    }

    public GitHubAddProjectItemPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubAddProjectItemPayloadBuilder owner(final String owner) {
        this.owner = owner;
        return this;
    }

    public GitHubAddProjectItemPayloadBuilder repo(final String repo) {
        this.repo = repo;
        return this;
    }

    public GitHubAddProjectItemPayloadBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubAddProjectItemPayload build() {
        return new GitHubAddProjectItemPayload(type, id, owner, repo, number);
    }
}
