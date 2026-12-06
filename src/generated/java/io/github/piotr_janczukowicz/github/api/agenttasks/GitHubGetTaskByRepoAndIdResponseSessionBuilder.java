package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseSessionBuilder {

    private String id;
    private String name;
    private GitHubGetTaskByRepoAndIdResponseSessionUser user;
    private GitHubGetTaskByRepoAndIdResponseSessionOwner owner;
    private GitHubGetTaskByRepoAndIdResponseSessionRepository repository;
    private String taskId;
    private GitHubGetTaskByRepoAndIdResponseSessionState state;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant completedAt;
    private String prompt;
    private String headRef;
    private String baseRef;
    private String model;
    private GitHubGetTaskByRepoAndIdResponseSessionUsage usage;
    private GitHubGetTaskByRepoAndIdResponseSessionError error;

    private GitHubGetTaskByRepoAndIdResponseSessionBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseSessionBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseSessionBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionBuilder builder(final GitHubGetTaskByRepoAndIdResponseSession from) {
        return new GitHubGetTaskByRepoAndIdResponseSessionBuilder()
                .id(from.id())
                .name(from.name())
                .user(from.user())
                .owner(from.owner())
                .repository(from.repository())
                .taskId(from.taskId())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .completedAt(from.completedAt())
                .prompt(from.prompt())
                .headRef(from.headRef())
                .baseRef(from.baseRef())
                .model(from.model())
                .usage(from.usage())
                .error(from.error());
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder user(final GitHubGetTaskByRepoAndIdResponseSessionUser user) {
        this.user = user;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder owner(final GitHubGetTaskByRepoAndIdResponseSessionOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder repository(final GitHubGetTaskByRepoAndIdResponseSessionRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder taskId(final String taskId) {
        this.taskId = taskId;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder state(final GitHubGetTaskByRepoAndIdResponseSessionState state) {
        this.state = state;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder usage(final GitHubGetTaskByRepoAndIdResponseSessionUsage usage) {
        this.usage = usage;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionBuilder error(final GitHubGetTaskByRepoAndIdResponseSessionError error) {
        this.error = error;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSession build() {
        return new GitHubGetTaskByRepoAndIdResponseSession(id, name, user, owner, repository, taskId, state, createdAt, updatedAt, completedAt, prompt, headRef, baseRef, model, usage, error);
    }
}
