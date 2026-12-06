package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubAuthorizationBuilder {

    private long id;
    private String url;
    private List<String> scopes;
    private String token;
    private String tokenLastEight;
    private String hashedToken;
    private GitHubAuthorizationApp app;
    private String note;
    private String noteUrl;
    private Instant updatedAt;
    private Instant createdAt;
    private String fingerprint;
    private GitHubSimpleUser user;
    private GitHubScopedInstallation installation;
    private Instant expiresAt;

    private GitHubAuthorizationBuilder() {}

    public static GitHubAuthorizationBuilder builder() {
        return new GitHubAuthorizationBuilder();
    }

    public static GitHubAuthorizationBuilder builder(final GitHubAuthorization from) {
        return new GitHubAuthorizationBuilder()
                .id(from.id())
                .url(from.url())
                .scopes(from.scopes())
                .token(from.token())
                .tokenLastEight(from.tokenLastEight())
                .hashedToken(from.hashedToken())
                .app(from.app())
                .note(from.note())
                .noteUrl(from.noteUrl())
                .updatedAt(from.updatedAt())
                .createdAt(from.createdAt())
                .fingerprint(from.fingerprint())
                .user(from.user())
                .installation(from.installation())
                .expiresAt(from.expiresAt());
    }

    public GitHubAuthorizationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubAuthorizationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubAuthorizationBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubAuthorizationBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitHubAuthorizationBuilder tokenLastEight(final String tokenLastEight) {
        this.tokenLastEight = tokenLastEight;
        return this;
    }

    public GitHubAuthorizationBuilder hashedToken(final String hashedToken) {
        this.hashedToken = hashedToken;
        return this;
    }

    public GitHubAuthorizationBuilder app(final GitHubAuthorizationApp app) {
        this.app = app;
        return this;
    }

    public GitHubAuthorizationBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubAuthorizationBuilder noteUrl(final String noteUrl) {
        this.noteUrl = noteUrl;
        return this;
    }

    public GitHubAuthorizationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubAuthorizationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubAuthorizationBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubAuthorizationBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubAuthorizationBuilder installation(final GitHubScopedInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubAuthorizationBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubAuthorization build() {
        return new GitHubAuthorization(id, url, scopes, token, tokenLastEight, hashedToken, app, note, noteUrl, updatedAt, createdAt, fingerprint, user, installation, expiresAt);
    }
}
