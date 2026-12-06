package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseBuilder {

    private String id;
    private String url;
    private String htmlUrl;
    private String name;
    private GitHubGetTaskByRepoAndIdResponseCreator creator;
    private GitHubGetTaskByRepoAndIdResponseCreatorType creatorType;
    private List<GitHubGetTaskByRepoAndIdResponseUserCollaborator> userCollaborators;
    private GitHubGetTaskByRepoAndIdResponseOwner owner;
    private GitHubGetTaskByRepoAndIdResponseRepository repository;
    private GitHubGetTaskByRepoAndIdResponseState state;
    private Integer sessionCount;
    private List<GitHubGetTaskByRepoAndIdResponseArtifact> artifacts;
    private Instant archivedAt;
    private Instant updatedAt;
    private Instant createdAt;
    private GitHubGetTaskByRepoAndIdResponseCustomAgent customAgent;
    private List<GitHubGetTaskByRepoAndIdResponseSession> sessions;

    private GitHubGetTaskByRepoAndIdResponseBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseBuilder builder(final GitHubGetTaskByRepoAndIdResponse from) {
        return new GitHubGetTaskByRepoAndIdResponseBuilder()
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

    public GitHubGetTaskByRepoAndIdResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder creator(final GitHubGetTaskByRepoAndIdResponseCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder creatorType(final GitHubGetTaskByRepoAndIdResponseCreatorType creatorType) {
        this.creatorType = creatorType;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder userCollaborators(final List<GitHubGetTaskByRepoAndIdResponseUserCollaborator> userCollaborators) {
        this.userCollaborators = userCollaborators;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder owner(final GitHubGetTaskByRepoAndIdResponseOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder repository(final GitHubGetTaskByRepoAndIdResponseRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder state(final GitHubGetTaskByRepoAndIdResponseState state) {
        this.state = state;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder sessionCount(final Integer sessionCount) {
        this.sessionCount = sessionCount;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder artifacts(final List<GitHubGetTaskByRepoAndIdResponseArtifact> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder customAgent(final GitHubGetTaskByRepoAndIdResponseCustomAgent customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseBuilder sessions(final List<GitHubGetTaskByRepoAndIdResponseSession> sessions) {
        this.sessions = sessions;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponse build() {
        return new GitHubGetTaskByRepoAndIdResponse(id, url, htmlUrl, name, creator, creatorType, userCollaborators, owner, repository, state, sessionCount, artifacts, archivedAt, updatedAt, createdAt, customAgent, sessions);
    }
}
