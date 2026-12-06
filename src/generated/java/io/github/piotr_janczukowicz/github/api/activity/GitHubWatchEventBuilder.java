package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWatchEventBuilder {

    private String action;

    private GitHubWatchEventBuilder() {}

    public static GitHubWatchEventBuilder builder() {
        return new GitHubWatchEventBuilder();
    }

    public static GitHubWatchEventBuilder builder(final GitHubWatchEvent from) {
        return new GitHubWatchEventBuilder()
                .action(from.action());
    }

    public GitHubWatchEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubWatchEvent build() {
        return new GitHubWatchEvent(action);
    }
}
