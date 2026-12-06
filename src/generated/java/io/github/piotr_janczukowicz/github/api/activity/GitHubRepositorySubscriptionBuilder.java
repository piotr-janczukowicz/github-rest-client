package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubRepositorySubscriptionBuilder {

    private boolean subscribed;
    private boolean ignored;
    private String reason;
    private Instant createdAt;
    private String url;
    private String repositoryUrl;

    private GitHubRepositorySubscriptionBuilder() {}

    public static GitHubRepositorySubscriptionBuilder builder() {
        return new GitHubRepositorySubscriptionBuilder();
    }

    public static GitHubRepositorySubscriptionBuilder builder(final GitHubRepositorySubscription from) {
        return new GitHubRepositorySubscriptionBuilder()
                .subscribed(from.subscribed())
                .ignored(from.ignored())
                .reason(from.reason())
                .createdAt(from.createdAt())
                .url(from.url())
                .repositoryUrl(from.repositoryUrl());
    }

    public GitHubRepositorySubscriptionBuilder subscribed(final boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitHubRepositorySubscriptionBuilder ignored(final boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubRepositorySubscriptionBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubRepositorySubscriptionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubRepositorySubscriptionBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubRepositorySubscriptionBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubRepositorySubscription build() {
        return new GitHubRepositorySubscription(subscribed, ignored, reason, createdAt, url, repositoryUrl);
    }
}
