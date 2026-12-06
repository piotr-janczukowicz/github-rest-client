package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubListAutomationRevisionsRevisionSnapshotBuilder {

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
    private GitHubListAutomationRevisionsRevisionSnapshotCreatedBy createdBy;

    private GitHubListAutomationRevisionsRevisionSnapshotBuilder() {}

    public static GitHubListAutomationRevisionsRevisionSnapshotBuilder builder() {
        return new GitHubListAutomationRevisionsRevisionSnapshotBuilder();
    }

    public static GitHubListAutomationRevisionsRevisionSnapshotBuilder builder(final GitHubListAutomationRevisionsRevisionSnapshot from) {
        return new GitHubListAutomationRevisionsRevisionSnapshotBuilder()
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

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder type(final GitHubAutomationType type) {
        this.type = type;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder triggers(final GitHubAutomationTriggers triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder reasoningEffort(final String reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshotBuilder createdBy(final GitHubListAutomationRevisionsRevisionSnapshotCreatedBy createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubListAutomationRevisionsRevisionSnapshot build() {
        return new GitHubListAutomationRevisionsRevisionSnapshot(id, name, enabled, type, requireActorWritePermission, triggers, prompt, tools, model, reasoningEffort, createdAt, updatedAt, createdBy);
    }
}
