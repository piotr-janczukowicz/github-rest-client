package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubThreadSubscriptionBuilder {

    private boolean subscribed;
    private boolean ignored;
    private String reason;
    private Instant createdAt;
    private String url;
    private String threadUrl;
    private String repositoryUrl;

    private GitHubThreadSubscriptionBuilder() {}

    public static GitHubThreadSubscriptionBuilder builder() {
        return new GitHubThreadSubscriptionBuilder();
    }

    public static GitHubThreadSubscriptionBuilder builder(final GitHubThreadSubscription from) {
        return new GitHubThreadSubscriptionBuilder()
                .subscribed(from.subscribed())
                .ignored(from.ignored())
                .reason(from.reason())
                .createdAt(from.createdAt())
                .url(from.url())
                .threadUrl(from.threadUrl())
                .repositoryUrl(from.repositoryUrl());
    }

    public GitHubThreadSubscriptionBuilder subscribed(final boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitHubThreadSubscriptionBuilder ignored(final boolean ignored) {
        this.ignored = ignored;
        return this;
    }

    public GitHubThreadSubscriptionBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubThreadSubscriptionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubThreadSubscriptionBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubThreadSubscriptionBuilder threadUrl(final String threadUrl) {
        this.threadUrl = threadUrl;
        return this;
    }

    public GitHubThreadSubscriptionBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubThreadSubscription build() {
        return new GitHubThreadSubscription(subscribed, ignored, reason, createdAt, url, threadUrl, repositoryUrl);
    }
}
