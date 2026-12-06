package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPublicEventBuilder {

    private GitHubPublicEventBuilder() {}

    public static GitHubPublicEventBuilder builder() {
        return new GitHubPublicEventBuilder();
    }

    public static GitHubPublicEventBuilder builder(final GitHubPublicEvent from) {
        return new GitHubPublicEventBuilder();
    }

    public GitHubPublicEvent build() {
        return new GitHubPublicEvent();
    }
}
