package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubProjectBuilder {

    private long id;
    private String nodeId;
    private GitHubSimpleUser owner;
    private GitHubSimpleUser creator;
    private String title;
    private String description;
    private boolean isPublic;
    private Instant closedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private int number;
    private String shortDescription;
    private Instant deletedAt;
    private GitHubSimpleUser deletedBy;
    private GitHubProjectState state;
    private GitHubProjectStatusUpdate latestStatusUpdate;
    private Boolean isTemplate;

    private GitHubProjectBuilder() {}

    public static GitHubProjectBuilder builder() {
        return new GitHubProjectBuilder();
    }

    public static GitHubProjectBuilder builder(final GitHubProject from) {
        return new GitHubProjectBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .owner(from.owner())
                .creator(from.creator())
                .title(from.title())
                .description(from.description())
                .isPublic(from.isPublic())
                .closedAt(from.closedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .number(from.number())
                .shortDescription(from.shortDescription())
                .deletedAt(from.deletedAt())
                .deletedBy(from.deletedBy())
                .state(from.state())
                .latestStatusUpdate(from.latestStatusUpdate())
                .isTemplate(from.isTemplate());
    }

    public GitHubProjectBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubProjectBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubProjectBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubProjectBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubProjectBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubProjectBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubProjectBuilder isPublic(final boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubProjectBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubProjectBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubProjectBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubProjectBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubProjectBuilder shortDescription(final String shortDescription) {
        this.shortDescription = shortDescription;
        return this;
    }

    public GitHubProjectBuilder deletedAt(final Instant deletedAt) {
        this.deletedAt = deletedAt;
        return this;
    }

    public GitHubProjectBuilder deletedBy(final GitHubSimpleUser deletedBy) {
        this.deletedBy = deletedBy;
        return this;
    }

    public GitHubProjectBuilder state(final GitHubProjectState state) {
        this.state = state;
        return this;
    }

    public GitHubProjectBuilder latestStatusUpdate(final GitHubProjectStatusUpdate latestStatusUpdate) {
        this.latestStatusUpdate = latestStatusUpdate;
        return this;
    }

    public GitHubProjectBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubProject build() {
        return new GitHubProject(id, nodeId, owner, creator, title, description, isPublic, closedAt, createdAt, updatedAt, number, shortDescription, deletedAt, deletedBy, state, latestStatusUpdate, isTemplate);
    }
}
