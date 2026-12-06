package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGetTaskByIdResponseBuilder {

    private String id;
    private String url;
    private String htmlUrl;
    private String name;
    private GitHubGetTaskByIdResponseCreator creator;
    private GitHubGetTaskByIdResponseCreatorType creatorType;
    private List<GitHubGetTaskByIdResponseUserCollaborator> userCollaborators;
    private GitHubGetTaskByIdResponseOwner owner;
    private GitHubGetTaskByIdResponseRepository repository;
    private GitHubGetTaskByIdResponseState state;
    private Integer sessionCount;
    private List<GitHubGetTaskByIdResponseArtifact> artifacts;
    private Instant archivedAt;
    private Instant updatedAt;
    private Instant createdAt;
    private GitHubGetTaskByIdResponseCustomAgent customAgent;
    private List<GitHubGetTaskByIdResponseSession> sessions;

    private GitHubGetTaskByIdResponseBuilder() {}

    public static GitHubGetTaskByIdResponseBuilder builder() {
        return new GitHubGetTaskByIdResponseBuilder();
    }

    public static GitHubGetTaskByIdResponseBuilder builder(final GitHubGetTaskByIdResponse from) {
        return new GitHubGetTaskByIdResponseBuilder()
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
                .customAgent(from.customAgent())
                .sessions(from.sessions());
    }

    public GitHubGetTaskByIdResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder creator(final GitHubGetTaskByIdResponseCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder creatorType(final GitHubGetTaskByIdResponseCreatorType creatorType) {
        this.creatorType = creatorType;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder userCollaborators(final List<GitHubGetTaskByIdResponseUserCollaborator> userCollaborators) {
        this.userCollaborators = userCollaborators;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder owner(final GitHubGetTaskByIdResponseOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder repository(final GitHubGetTaskByIdResponseRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder state(final GitHubGetTaskByIdResponseState state) {
        this.state = state;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder sessionCount(final Integer sessionCount) {
        this.sessionCount = sessionCount;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder artifacts(final List<GitHubGetTaskByIdResponseArtifact> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder customAgent(final GitHubGetTaskByIdResponseCustomAgent customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubGetTaskByIdResponseBuilder sessions(final List<GitHubGetTaskByIdResponseSession> sessions) {
        this.sessions = sessions;
        return this;
    }

    public GitHubGetTaskByIdResponse build() {
        return new GitHubGetTaskByIdResponse(id, url, htmlUrl, name, creator, creatorType, userCollaborators, owner, repository, state, sessionCount, artifacts, archivedAt, updatedAt, createdAt, customAgent, sessions);
    }
}
