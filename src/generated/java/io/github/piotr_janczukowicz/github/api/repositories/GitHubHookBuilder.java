package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubHookBuilder {

    private String type;
    private long id;
    private String name;
    private boolean active;
    private List<String> events;
    private GitHubWebhookConfig config;
    private Instant updatedAt;
    private Instant createdAt;
    private String url;
    private String testUrl;
    private String pingUrl;
    private String deliveriesUrl;
    private GitHubHookResponse lastResponse;

    private GitHubHookBuilder() {}

    public static GitHubHookBuilder builder() {
        return new GitHubHookBuilder();
    }

    public static GitHubHookBuilder builder(final GitHubHook from) {
        return new GitHubHookBuilder()
                .type(from.type())
                .id(from.id())
                .name(from.name())
                .active(from.active())
                .events(from.events())
                .config(from.config())
                .updatedAt(from.updatedAt())
                .createdAt(from.createdAt())
                .url(from.url())
                .testUrl(from.testUrl())
                .pingUrl(from.pingUrl())
                .deliveriesUrl(from.deliveriesUrl())
                .lastResponse(from.lastResponse());
    }

    public GitHubHookBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubHookBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubHookBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitHubHookBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubHookBuilder config(final GitHubWebhookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubHookBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubHookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubHookBuilder testUrl(final String testUrl) {
        this.testUrl = testUrl;
        return this;
    }

    public GitHubHookBuilder pingUrl(final String pingUrl) {
        this.pingUrl = pingUrl;
        return this;
    }

    public GitHubHookBuilder deliveriesUrl(final String deliveriesUrl) {
        this.deliveriesUrl = deliveriesUrl;
        return this;
    }

    public GitHubHookBuilder lastResponse(final GitHubHookResponse lastResponse) {
        this.lastResponse = lastResponse;
        return this;
    }

    public GitHubHook build() {
        return new GitHubHook(type, id, name, active, events, config, updatedAt, createdAt, url, testUrl, pingUrl, deliveriesUrl, lastResponse);
    }
}
