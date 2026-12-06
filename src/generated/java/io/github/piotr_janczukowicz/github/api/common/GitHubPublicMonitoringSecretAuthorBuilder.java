package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPublicMonitoringSecretAuthorBuilder {

    private String login;
    private String avatarUrl;
    private String htmlUrl;

    private GitHubPublicMonitoringSecretAuthorBuilder() {}

    public static GitHubPublicMonitoringSecretAuthorBuilder builder() {
        return new GitHubPublicMonitoringSecretAuthorBuilder();
    }

    public static GitHubPublicMonitoringSecretAuthorBuilder builder(final GitHubPublicMonitoringSecretAuthor from) {
        return new GitHubPublicMonitoringSecretAuthorBuilder()
                .login(from.login())
                .avatarUrl(from.avatarUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubPublicMonitoringSecretAuthorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubPublicMonitoringSecretAuthorBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubPublicMonitoringSecretAuthorBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPublicMonitoringSecretAuthor build() {
        return new GitHubPublicMonitoringSecretAuthor(login, avatarUrl, htmlUrl);
    }
}
