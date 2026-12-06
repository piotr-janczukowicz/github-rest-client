package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserContextItemBuilder {

    private String message;
    private String octicon;

    private GitHubUserContextItemBuilder() {}

    public static GitHubUserContextItemBuilder builder() {
        return new GitHubUserContextItemBuilder();
    }

    public static GitHubUserContextItemBuilder builder(final GitHubUserContextItem from) {
        return new GitHubUserContextItemBuilder()
                .message(from.message())
                .octicon(from.octicon());
    }

    public GitHubUserContextItemBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubUserContextItemBuilder octicon(final String octicon) {
        this.octicon = octicon;
        return this;
    }

    public GitHubUserContextItem build() {
        return new GitHubUserContextItem(message, octicon);
    }
}
