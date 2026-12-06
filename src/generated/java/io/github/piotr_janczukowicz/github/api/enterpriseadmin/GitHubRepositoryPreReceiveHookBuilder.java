package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryPreReceiveHookBuilder {

    private Long id;
    private String name;
    private String enforcement;
    private String configurationUrl;

    private GitHubRepositoryPreReceiveHookBuilder() {}

    public static GitHubRepositoryPreReceiveHookBuilder builder() {
        return new GitHubRepositoryPreReceiveHookBuilder();
    }

    public static GitHubRepositoryPreReceiveHookBuilder builder(final GitHubRepositoryPreReceiveHook from) {
        return new GitHubRepositoryPreReceiveHookBuilder()
                .id(from.id())
                .name(from.name())
                .enforcement(from.enforcement())
                .configurationUrl(from.configurationUrl());
    }

    public GitHubRepositoryPreReceiveHookBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryPreReceiveHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryPreReceiveHookBuilder enforcement(final String enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubRepositoryPreReceiveHookBuilder configurationUrl(final String configurationUrl) {
        this.configurationUrl = configurationUrl;
        return this;
    }

    public GitHubRepositoryPreReceiveHook build() {
        return new GitHubRepositoryPreReceiveHook(id, name, enforcement, configurationUrl);
    }
}
