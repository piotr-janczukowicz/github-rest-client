package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubListTasksTaskBuilder {

    private String id;
    private String url;
    private String htmlUrl;
    private String name;
    private GitHubListTasksTaskCreator creator;
    private GitHubListTasksTaskCreatorType creatorType;
    private List<GitHubListTasksTaskUserCollaborator> userCollaborators;
    private GitHubListTasksTaskOwner owner;
    private GitHubListTasksTaskRepository repository;
    private GitHubListTasksTaskState state;
    private Integer sessionCount;
    private List<GitHubListTasksTaskArtifact> artifacts;
    private Instant archivedAt;
    private Instant updatedAt;
    private Instant createdAt;
    private GitHubListTasksTaskCustomAgent customAgent;

    private GitHubListTasksTaskBuilder() {}

    public static GitHubListTasksTaskBuilder builder() {
        return new GitHubListTasksTaskBuilder();
    }

    public static GitHubListTasksTaskBuilder builder(final GitHubListTasksTask from) {
        return new GitHubListTasksTaskBuilder()
                .id(from.id())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .name(from.name())
                .creator(from.creator())
                .creatorType(from.creatorType())
                .userCollaborators(from.userCollaborators())
                .owner(from.owner())
                .repository(from.repository())
                .state(from.state())
                .sessionCount(from.sessionCount())
                .artifacts(from.artifacts())
                .archivedAt(from.archivedAt())
                .updatedAt(from.updatedAt())
                .createdAt(from.createdAt())
                .customAgent(from.customAgent());
    }

    public GitHubListTasksTaskBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksTaskBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubListTasksTaskBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubListTasksTaskBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListTasksTaskBuilder creator(final GitHubListTasksTaskCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubListTasksTaskBuilder creatorType(final GitHubListTasksTaskCreatorType creatorType) {
        this.creatorType = creatorType;
        return this;
    }

    public GitHubListTasksTaskBuilder userCollaborators(final List<GitHubListTasksTaskUserCollaborator> userCollaborators) {
        this.userCollaborators = userCollaborators;
        return this;
    }

    public GitHubListTasksTaskBuilder owner(final GitHubListTasksTaskOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubListTasksTaskBuilder repository(final GitHubListTasksTaskRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubListTasksTaskBuilder state(final GitHubListTasksTaskState state) {
        this.state = state;
        return this;
    }

    public GitHubListTasksTaskBuilder sessionCount(final Integer sessionCount) {
        this.sessionCount = sessionCount;
        return this;
    }

    public GitHubListTasksTaskBuilder artifacts(final List<GitHubListTasksTaskArtifact> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitHubListTasksTaskBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubListTasksTaskBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubListTasksTaskBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubListTasksTaskBuilder customAgent(final GitHubListTasksTaskCustomAgent customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubListTasksTask build() {
        return new GitHubListTasksTask(id, url, htmlUrl, name, creator, creatorType, userCollaborators, owner, repository, state, sessionCount, artifacts, archivedAt, updatedAt, createdAt, customAgent);
    }
}
