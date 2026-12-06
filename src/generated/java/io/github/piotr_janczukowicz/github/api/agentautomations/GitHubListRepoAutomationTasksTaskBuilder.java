package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubListRepoAutomationTasksTaskBuilder {

    private String id;
    private String url;
    private String htmlUrl;
    private String name;
    private List<GitHubListRepoAutomationTasksTaskClient> clients;
    private GitHubListRepoAutomationTasksTaskCreator creator;
    private GitHubListRepoAutomationTasksTaskCreatorType creatorType;
    private List<GitHubListRepoAutomationTasksTaskUserCollaborator> userCollaborators;
    private GitHubListRepoAutomationTasksTaskOwner owner;
    private GitHubListRepoAutomationTasksTaskRepository repository;
    private GitHubListRepoAutomationTasksTaskState state;
    private Integer sessionCount;
    private List<GitHubListRepoAutomationTasksTaskArtifact> artifacts;
    private Instant archivedAt;
    private Instant updatedAt;
    private Instant createdAt;
    private GitHubListRepoAutomationTasksTaskCustomAgent customAgent;

    private GitHubListRepoAutomationTasksTaskBuilder() {}

    public static GitHubListRepoAutomationTasksTaskBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskBuilder builder(final GitHubListRepoAutomationTasksTask from) {
        return new GitHubListRepoAutomationTasksTaskBuilder()
                .id(from.id())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .name(from.name())
                .clients(from.clients())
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

    public GitHubListRepoAutomationTasksTaskBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder clients(final List<GitHubListRepoAutomationTasksTaskClient> clients) {
        this.clients = clients;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder creator(final GitHubListRepoAutomationTasksTaskCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder creatorType(final GitHubListRepoAutomationTasksTaskCreatorType creatorType) {
        this.creatorType = creatorType;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder userCollaborators(final List<GitHubListRepoAutomationTasksTaskUserCollaborator> userCollaborators) {
        this.userCollaborators = userCollaborators;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder owner(final GitHubListRepoAutomationTasksTaskOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder repository(final GitHubListRepoAutomationTasksTaskRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder state(final GitHubListRepoAutomationTasksTaskState state) {
        this.state = state;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder sessionCount(final Integer sessionCount) {
        this.sessionCount = sessionCount;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder artifacts(final List<GitHubListRepoAutomationTasksTaskArtifact> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskBuilder customAgent(final GitHubListRepoAutomationTasksTaskCustomAgent customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubListRepoAutomationTasksTask build() {
        return new GitHubListRepoAutomationTasksTask(id, url, htmlUrl, name, clients, creator, creatorType, userCollaborators, owner, repository, state, sessionCount, artifacts, archivedAt, updatedAt, createdAt, customAgent);
    }
}
