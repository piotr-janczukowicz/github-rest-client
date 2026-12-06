package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubListTasksForRepoTaskBuilder {

    private String id;
    private String url;
    private String htmlUrl;
    private String name;
    private GitHubListTasksForRepoTaskCreator creator;
    private GitHubListTasksForRepoTaskCreatorType creatorType;
    private List<GitHubListTasksForRepoTaskUserCollaborator> userCollaborators;
    private GitHubListTasksForRepoTaskOwner owner;
    private GitHubListTasksForRepoTaskRepository repository;
    private GitHubListTasksForRepoTaskState state;
    private Integer sessionCount;
    private List<GitHubListTasksForRepoTaskArtifact> artifacts;
    private Instant archivedAt;
    private Instant updatedAt;
    private Instant createdAt;
    private GitHubListTasksForRepoTaskCustomAgent customAgent;

    private GitHubListTasksForRepoTaskBuilder() {}

    public static GitHubListTasksForRepoTaskBuilder builder() {
        return new GitHubListTasksForRepoTaskBuilder();
    }

    public static GitHubListTasksForRepoTaskBuilder builder(final GitHubListTasksForRepoTask from) {
        return new GitHubListTasksForRepoTaskBuilder()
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

    public GitHubListTasksForRepoTaskBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder creator(final GitHubListTasksForRepoTaskCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder creatorType(final GitHubListTasksForRepoTaskCreatorType creatorType) {
        this.creatorType = creatorType;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder userCollaborators(final List<GitHubListTasksForRepoTaskUserCollaborator> userCollaborators) {
        this.userCollaborators = userCollaborators;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder owner(final GitHubListTasksForRepoTaskOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder repository(final GitHubListTasksForRepoTaskRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder state(final GitHubListTasksForRepoTaskState state) {
        this.state = state;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder sessionCount(final Integer sessionCount) {
        this.sessionCount = sessionCount;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder artifacts(final List<GitHubListTasksForRepoTaskArtifact> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubListTasksForRepoTaskBuilder customAgent(final GitHubListTasksForRepoTaskCustomAgent customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubListTasksForRepoTask build() {
        return new GitHubListTasksForRepoTask(id, url, htmlUrl, name, creator, creatorType, userCollaborators, owner, repository, state, sessionCount, artifacts, archivedAt, updatedAt, createdAt, customAgent);
    }
}
