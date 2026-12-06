package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubListAutomationsItemBuilder {

    private List<String> tools;
    private String id;
    private GitHubListAutomationsItemRepository repository;
    private String name;
    private Boolean enabled;
    private GitHubAutomationType type;
    private Boolean requireActorWritePermission;
    private String model;
    private String reasoningEffort;
    private GitHubAutomationTriggers triggers;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubListAutomationsItemCreatedBy createdBy;

    private GitHubListAutomationsItemBuilder() {}

    public static GitHubListAutomationsItemBuilder builder() {
        return new GitHubListAutomationsItemBuilder();
    }

    public static GitHubListAutomationsItemBuilder builder(final GitHubListAutomationsItem from) {
        return new GitHubListAutomationsItemBuilder()
                .tools(from.tools())
                .id(from.id())
                .repository(from.repository())
                .name(from.name())
                .enabled(from.enabled())
                .type(from.type())
                .requireActorWritePermission(from.requireActorWritePermission())
                .model(from.model())
                .reasoningEffort(from.reasoningEffort())
                .triggers(from.triggers())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .createdBy(from.createdBy());
    }

    public GitHubListAutomationsItemBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubListAutomationsItemBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListAutomationsItemBuilder repository(final GitHubListAutomationsItemRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubListAutomationsItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListAutomationsItemBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubListAutomationsItemBuilder type(final GitHubAutomationType type) {
        this.type = type;
        return this;
    }

    public GitHubListAutomationsItemBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubListAutomationsItemBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubListAutomationsItemBuilder reasoningEffort(final String reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubListAutomationsItemBuilder triggers(final GitHubAutomationTriggers triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubListAutomationsItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubListAutomationsItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubListAutomationsItemBuilder createdBy(final GitHubListAutomationsItemCreatedBy createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubListAutomationsItem build() {
        return new GitHubListAutomationsItem(tools, id, repository, name, enabled, type, requireActorWritePermission, model, reasoningEffort, triggers, createdAt, updatedAt, createdBy);
    }
}
