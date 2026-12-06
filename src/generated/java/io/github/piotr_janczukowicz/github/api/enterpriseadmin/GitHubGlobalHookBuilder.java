package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGlobalHookBuilder {

    private String type;
    private Long id;
    private String name;
    private Boolean active;
    private List<String> events;
    private GitHubGlobalHookConfig config;
    private Instant updatedAt;
    private Instant createdAt;
    private String url;
    private String pingUrl;

    private GitHubGlobalHookBuilder() {}

    public static GitHubGlobalHookBuilder builder() {
        return new GitHubGlobalHookBuilder();
    }

    public static GitHubGlobalHookBuilder builder(final GitHubGlobalHook from) {
        return new GitHubGlobalHookBuilder()
                .type(from.type())
                .id(from.id())
                .name(from.name())
                .active(from.active())
                .events(from.events())
                .config(from.config())
                .updatedAt(from.updatedAt())
                .createdAt(from.createdAt())
                .url(from.url())
                .pingUrl(from.pingUrl());
    }

    public GitHubGlobalHookBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGlobalHookBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGlobalHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGlobalHookBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubGlobalHookBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubGlobalHookBuilder config(final GitHubGlobalHookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubGlobalHookBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGlobalHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGlobalHookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGlobalHookBuilder pingUrl(final String pingUrl) {
        this.pingUrl = pingUrl;
        return this;
    }

    public GitHubGlobalHook build() {
        return new GitHubGlobalHook(type, id, name, active, events, config, updatedAt, createdAt, url, pingUrl);
    }
}
