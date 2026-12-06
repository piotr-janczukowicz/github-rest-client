package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCreateTaskInRepoResponseBuilder {

    private String id;
    private String url;
    private String htmlUrl;
    private String name;
    private GitHubCreateTaskInRepoResponseCreator creator;
    private GitHubCreateTaskInRepoResponseCreatorType creatorType;
    private List<GitHubCreateTaskInRepoResponseUserCollaborator> userCollaborators;
    private GitHubCreateTaskInRepoResponseOwner owner;
    private GitHubCreateTaskInRepoResponseRepository repository;
    private GitHubCreateTaskInRepoResponseState state;
    private Integer sessionCount;
    private List<GitHubCreateTaskInRepoResponseArtifact> artifacts;
    private Instant archivedAt;
    private Instant updatedAt;
    private Instant createdAt;
    private GitHubCreateTaskInRepoResponseCustomAgent customAgent;

    private GitHubCreateTaskInRepoResponseBuilder() {}

    public static GitHubCreateTaskInRepoResponseBuilder builder() {
        return new GitHubCreateTaskInRepoResponseBuilder();
    }

    public static GitHubCreateTaskInRepoResponseBuilder builder(final GitHubCreateTaskInRepoResponse from) {
        return new GitHubCreateTaskInRepoResponseBuilder()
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

    public GitHubCreateTaskInRepoResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder creator(final GitHubCreateTaskInRepoResponseCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder creatorType(final GitHubCreateTaskInRepoResponseCreatorType creatorType) {
        this.creatorType = creatorType;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder userCollaborators(final List<GitHubCreateTaskInRepoResponseUserCollaborator> userCollaborators) {
        this.userCollaborators = userCollaborators;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder owner(final GitHubCreateTaskInRepoResponseOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder repository(final GitHubCreateTaskInRepoResponseRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder state(final GitHubCreateTaskInRepoResponseState state) {
        this.state = state;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder sessionCount(final Integer sessionCount) {
        this.sessionCount = sessionCount;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder artifacts(final List<GitHubCreateTaskInRepoResponseArtifact> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCreateTaskInRepoResponseBuilder customAgent(final GitHubCreateTaskInRepoResponseCustomAgent customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubCreateTaskInRepoResponse build() {
        return new GitHubCreateTaskInRepoResponse(id, url, htmlUrl, name, creator, creatorType, userCollaborators, owner, repository, state, sessionCount, artifacts, archivedAt, updatedAt, createdAt, customAgent);
    }
}
