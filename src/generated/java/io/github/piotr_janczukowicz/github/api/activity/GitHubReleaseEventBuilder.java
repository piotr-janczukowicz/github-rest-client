package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReleaseEventBuilder {

    private String action;
    private GitHubReleaseEventRelease release;

    private GitHubReleaseEventBuilder() {}

    public static GitHubReleaseEventBuilder builder() {
        return new GitHubReleaseEventBuilder();
    }

    public static GitHubReleaseEventBuilder builder(final GitHubReleaseEvent from) {
        return new GitHubReleaseEventBuilder()
                .action(from.action())
                .release(from.release());
    }

    public GitHubReleaseEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubReleaseEventBuilder release(final GitHubReleaseEventRelease release) {
        this.release = release;
        return this;
    }

    public GitHubReleaseEvent build() {
        return new GitHubReleaseEvent(action, release);
    }
}
