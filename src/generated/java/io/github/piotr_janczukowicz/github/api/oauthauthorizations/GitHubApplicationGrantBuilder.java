package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubApplicationGrantBuilder {

    private long id;
    private String url;
    private GitHubApplicationGrantApp app;
    private Instant createdAt;
    private Instant updatedAt;
    private List<String> scopes;
    private GitHubSimpleUser user;

    private GitHubApplicationGrantBuilder() {}

    public static GitHubApplicationGrantBuilder builder() {
        return new GitHubApplicationGrantBuilder();
    }

    public static GitHubApplicationGrantBuilder builder(final GitHubApplicationGrant from) {
        return new GitHubApplicationGrantBuilder()
                .id(from.id())
                .url(from.url())
                .app(from.app())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .scopes(from.scopes())
                .user(from.user());
    }

    public GitHubApplicationGrantBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubApplicationGrantBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubApplicationGrantBuilder app(final GitHubApplicationGrantApp app) {
        this.app = app;
        return this;
    }

    public GitHubApplicationGrantBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubApplicationGrantBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubApplicationGrantBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubApplicationGrantBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubApplicationGrant build() {
        return new GitHubApplicationGrant(id, url, app, createdAt, updatedAt, scopes, user);
    }
}
