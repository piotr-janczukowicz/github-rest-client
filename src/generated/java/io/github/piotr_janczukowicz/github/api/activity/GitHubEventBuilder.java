package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubEventBuilder {

    private String id;
    private String type;
    private GitHubActor actor;
    private GitHubEventRepo repo;
    private GitHubActor org;
    private GitHubEventPayload payload;
    private boolean isPublic;
    private Instant createdAt;

    private GitHubEventBuilder() {}

    public static GitHubEventBuilder builder() {
        return new GitHubEventBuilder();
    }

    public static GitHubEventBuilder builder(final GitHubEvent from) {
        return new GitHubEventBuilder()
                .id(from.id())
                .type(from.type())
                .actor(from.actor())
                .repo(from.repo())
                .org(from.org())
                .payload(from.payload())
                .isPublic(from.isPublic())
                .createdAt(from.createdAt());
    }

    public GitHubEventBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubEventBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubEventBuilder actor(final GitHubActor actor) {
        this.actor = actor;
        return this;
    }

    public GitHubEventBuilder repo(final GitHubEventRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubEventBuilder org(final GitHubActor org) {
        this.org = org;
        return this;
    }

    public GitHubEventBuilder payload(final GitHubEventPayload payload) {
        this.payload = payload;
        return this;
    }

    public GitHubEventBuilder isPublic(final boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEvent build() {
        return new GitHubEvent(id, type, actor, repo, org, payload, isPublic, createdAt);
    }
}
