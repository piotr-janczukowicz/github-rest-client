package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetThreadSubscriptionPayloadBuilder {

    private Boolean ignored;

    private GitHubSetThreadSubscriptionPayloadBuilder() {}

    public static GitHubSetThreadSubscriptionPayloadBuilder builder() {
        return new GitHubSetThreadSubscriptionPayloadBuilder();
    }

    public static GitHubSetThreadSubscriptionPayloadBuilder builder(final GitHubSetThreadSubscriptionPayload from) {
        return new GitHubSetThreadSubscriptionPayloadBuilder()
                .ignored(from.ignored());
    }

    public GitHubSetThreadSubscriptionPayloadBuilder ignored(final Boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubSetThreadSubscriptionPayload build() {
        return new GitHubSetThreadSubscriptionPayload(ignored);
    }
}
