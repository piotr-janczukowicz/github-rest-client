package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGlobalHookWithoutSecretBuilder {

    private String type;
    private Long id;
    private String name;
    private Boolean active;
    private List<String> events;
    private GitHubGlobalHookWithoutSecretConfig config;
    private Instant updatedAt;
    private Instant createdAt;
    private String url;
    private String pingUrl;

    private GitHubGlobalHookWithoutSecretBuilder() {}

    public static GitHubGlobalHookWithoutSecretBuilder builder() {
        return new GitHubGlobalHookWithoutSecretBuilder();
    }

    public static GitHubGlobalHookWithoutSecretBuilder builder(final GitHubGlobalHookWithoutSecret from) {
        return new GitHubGlobalHookWithoutSecretBuilder()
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

    public GitHubGlobalHookWithoutSecretBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder config(final GitHubGlobalHookWithoutSecretConfig config) {
        this.config = config;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGlobalHookWithoutSecretBuilder pingUrl(final String pingUrl) {
        this.pingUrl = pingUrl;
        return this;
    }

    public GitHubGlobalHookWithoutSecret build() {
        return new GitHubGlobalHookWithoutSecret(type, id, name, active, events, config, updatedAt, createdAt, url, pingUrl);
    }
}
