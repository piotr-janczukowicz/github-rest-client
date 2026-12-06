package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.time.Instant;

@Generated
public final class GitHubThreadBuilder {

    private String id;
    private GitHubMinimalRepository repository;
    private GitHubThreadSubject subject;
    private String reason;
    private boolean unread;
    private Instant updatedAt;
    private Instant lastReadAt;
    private String url;
    private String subscriptionUrl;

    private GitHubThreadBuilder() {}

    public static GitHubThreadBuilder builder() {
        return new GitHubThreadBuilder();
    }

    public static GitHubThreadBuilder builder(final GitHubThread from) {
        return new GitHubThreadBuilder()
                .id(from.id())
                .repository(from.repository())
                .subject(from.subject())
                .reason(from.reason())
                .unread(from.unread())
                .updatedAt(from.updatedAt())
                .lastReadAt(from.lastReadAt())
                .url(from.url())
                .subscriptionUrl(from.subscriptionUrl());
    }

    public GitHubThreadBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubThreadBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubThreadBuilder subject(final GitHubThreadSubject subject) {
        this.subject = subject;
        return this;
    }

    public GitHubThreadBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubThreadBuilder unread(final boolean unread) {
        this.unread = unread;
        return this;
    }

    public GitHubThreadBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubThreadBuilder lastReadAt(final Instant lastReadAt) {
        this.lastReadAt = lastReadAt;
        return this;
    }

    public GitHubThreadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubThreadBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubThread build() {
        return new GitHubThread(id, repository, subject, reason, unread, updatedAt, lastReadAt, url, subscriptionUrl);
    }
}
