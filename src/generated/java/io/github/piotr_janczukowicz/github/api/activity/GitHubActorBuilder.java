package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActorBuilder {

    private long id;
    private String login;
    private String displayLogin;
    private String gravatarId;
    private String url;
    private String avatarUrl;

    private GitHubActorBuilder() {}

    public static GitHubActorBuilder builder() {
        return new GitHubActorBuilder();
    }

    public static GitHubActorBuilder builder(final GitHubActor from) {
        return new GitHubActorBuilder()
                .id(from.id())
                .login(from.login())
                .displayLogin(from.displayLogin())
                .gravatarId(from.gravatarId())
                .url(from.url())
                .avatarUrl(from.avatarUrl());
    }

    public GitHubActorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubActorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubActorBuilder displayLogin(final String displayLogin) {
        this.displayLogin = displayLogin;
        return this;
    }

    public GitHubActorBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubActorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubActorBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubActor build() {
        return new GitHubActor(id, login, displayLogin, gravatarId, url, avatarUrl);
    }
}
