package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarkNotificationsAsReadResponseBuilder {

    private String message;

    private GitHubMarkNotificationsAsReadResponseBuilder() {}

    public static GitHubMarkNotificationsAsReadResponseBuilder builder() {
        return new GitHubMarkNotificationsAsReadResponseBuilder();
    }

    public static GitHubMarkNotificationsAsReadResponseBuilder builder(final GitHubMarkNotificationsAsReadResponse from) {
        return new GitHubMarkNotificationsAsReadResponseBuilder()
                .message(from.message());
    }

    public GitHubMarkNotificationsAsReadResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubMarkNotificationsAsReadResponse build() {
        return new GitHubMarkNotificationsAsReadResponse(message);
    }
}
