package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarkRepoNotificationsAsReadResponseBuilder {

    private String message;
    private String url;

    private GitHubMarkRepoNotificationsAsReadResponseBuilder() {}

    public static GitHubMarkRepoNotificationsAsReadResponseBuilder builder() {
        return new GitHubMarkRepoNotificationsAsReadResponseBuilder();
    }

    public static GitHubMarkRepoNotificationsAsReadResponseBuilder builder(final GitHubMarkRepoNotificationsAsReadResponse from) {
        return new GitHubMarkRepoNotificationsAsReadResponseBuilder()
                .message(from.message())
                .url(from.url());
    }

    public GitHubMarkRepoNotificationsAsReadResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubMarkRepoNotificationsAsReadResponseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubMarkRepoNotificationsAsReadResponse build() {
        return new GitHubMarkRepoNotificationsAsReadResponse(message, url);
    }
}
