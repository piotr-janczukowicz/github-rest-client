package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGetTaskByIdResponseSessionBuilder {

    private String id;
    private String name;
    private GitHubGetTaskByIdResponseSessionUser user;
    private GitHubGetTaskByIdResponseSessionOwner owner;
    private GitHubGetTaskByIdResponseSessionRepository repository;
    private String taskId;
    private GitHubGetTaskByIdResponseSessionState state;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant completedAt;
    private String prompt;
    private String headRef;
    private String baseRef;
    private String model;
    private GitHubGetTaskByIdResponseSessionUsage usage;
    private GitHubGetTaskByIdResponseSessionError error;

    private GitHubGetTaskByIdResponseSessionBuilder() {}

    public static GitHubGetTaskByIdResponseSessionBuilder builder() {
        return new GitHubGetTaskByIdResponseSessionBuilder();
    }

    public static GitHubGetTaskByIdResponseSessionBuilder builder(final GitHubGetTaskByIdResponseSession from) {
        return new GitHubGetTaskByIdResponseSessionBuilder()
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

    public GitHubGetTaskByIdResponseSessionBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder user(final GitHubGetTaskByIdResponseSessionUser user) {
        this.user = user;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder owner(final GitHubGetTaskByIdResponseSessionOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder repository(final GitHubGetTaskByIdResponseSessionRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder taskId(final String taskId) {
        this.taskId = taskId;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder state(final GitHubGetTaskByIdResponseSessionState state) {
        this.state = state;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder usage(final GitHubGetTaskByIdResponseSessionUsage usage) {
        this.usage = usage;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionBuilder error(final GitHubGetTaskByIdResponseSessionError error) {
        this.error = error;
        return this;
    }

    public GitHubGetTaskByIdResponseSession build() {
        return new GitHubGetTaskByIdResponseSession(id, name, user, owner, repository, taskId, state, createdAt, updatedAt, completedAt, prompt, headRef, baseRef, model, usage, error);
    }
}
