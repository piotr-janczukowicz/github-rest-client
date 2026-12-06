package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubOrgHookBuilder {

    private long id;
    private String url;
    private String pingUrl;
    private String deliveriesUrl;
    private String name;
    private List<String> events;
    private boolean active;
    private GitHubOrgHookConfig config;
    private Instant updatedAt;
    private Instant createdAt;
    private String type;

    private GitHubOrgHookBuilder() {}

    public static GitHubOrgHookBuilder builder() {
        return new GitHubOrgHookBuilder();
    }

    public static GitHubOrgHookBuilder builder(final GitHubOrgHook from) {
        return new GitHubOrgHookBuilder()
                .id(from.id())
                .url(from.url())
                .pingUrl(from.pingUrl())
                .deliveriesUrl(from.deliveriesUrl())
                .name(from.name())
                .events(from.events())
                .active(from.active())
                .config(from.config())
                .updatedAt(from.updatedAt())
                .createdAt(from.createdAt())
                .type(from.type());
    }

    public GitHubOrgHookBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrgHookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrgHookBuilder pingUrl(final String pingUrl) {
        this.pingUrl = pingUrl;
        return this;
    }

    public GitHubOrgHookBuilder deliveriesUrl(final String deliveriesUrl) {
        this.deliveriesUrl = deliveriesUrl;
        return this;
    }

    public GitHubOrgHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrgHookBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubOrgHookBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitHubOrgHookBuilder config(final GitHubOrgHookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubOrgHookBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrgHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrgHookBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubOrgHook build() {
        return new GitHubOrgHook(id, url, pingUrl, deliveriesUrl, name, events, active, config, updatedAt, createdAt, type);
    }
}
