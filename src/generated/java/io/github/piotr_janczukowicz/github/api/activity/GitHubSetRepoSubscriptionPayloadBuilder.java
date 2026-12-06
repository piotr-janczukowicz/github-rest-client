package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetRepoSubscriptionPayloadBuilder {

    private Boolean subscribed;
    private Boolean ignored;

    private GitHubSetRepoSubscriptionPayloadBuilder() {}

    public static GitHubSetRepoSubscriptionPayloadBuilder builder() {
        return new GitHubSetRepoSubscriptionPayloadBuilder();
    }

    public static GitHubSetRepoSubscriptionPayloadBuilder builder(final GitHubSetRepoSubscriptionPayload from) {
        return new GitHubSetRepoSubscriptionPayloadBuilder()
                .subscribed(from.subscribed())
                .ignored(from.ignored());
    }

    public GitHubSetRepoSubscriptionPayloadBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitHubSetRepoSubscriptionPayloadBuilder ignored(final Boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubSetRepoSubscriptionPayload build() {
        return new GitHubSetRepoSubscriptionPayload(subscribed, ignored);
    }
}
