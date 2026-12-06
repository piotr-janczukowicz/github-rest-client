package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGetAutomationRevisionResponseSnapshotBuilder {

    private String id;
    private String name;
    private Boolean enabled;
    private GitHubAutomationType type;
    private Boolean requireActorWritePermission;
    private GitHubAutomationTriggers triggers;
    private String prompt;
    private List<String> tools;
    private String model;
    private String reasoningEffort;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubGetAutomationRevisionResponseSnapshotCreatedBy createdBy;

    private GitHubGetAutomationRevisionResponseSnapshotBuilder() {}

    public static GitHubGetAutomationRevisionResponseSnapshotBuilder builder() {
        return new GitHubGetAutomationRevisionResponseSnapshotBuilder();
    }

    public static GitHubGetAutomationRevisionResponseSnapshotBuilder builder(final GitHubGetAutomationRevisionResponseSnapshot from) {
        return new GitHubGetAutomationRevisionResponseSnapshotBuilder()
                .id(from.id())
                .name(from.name())
                .enabled(from.enabled())
                .type(from.type())
                .requireActorWritePermission(from.requireActorWritePermission())
                .triggers(from.triggers())
                .prompt(from.prompt())
                .tools(from.tools())
                .model(from.model())
                .reasoningEffort(from.reasoningEffort())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .createdBy(from.createdBy());
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder type(final GitHubAutomationType type) {
        this.type = type;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder triggers(final GitHubAutomationTriggers triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder reasoningEffort(final String reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshotBuilder createdBy(final GitHubGetAutomationRevisionResponseSnapshotCreatedBy createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubGetAutomationRevisionResponseSnapshot build() {
        return new GitHubGetAutomationRevisionResponseSnapshot(id, name, enabled, type, requireActorWritePermission, triggers, prompt, tools, model, reasoningEffort, createdAt, updatedAt, createdBy);
    }
}
