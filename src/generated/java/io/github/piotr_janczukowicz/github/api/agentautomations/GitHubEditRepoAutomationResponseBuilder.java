package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubEditRepoAutomationResponseBuilder {

    private String id;
    private List<String> tagIds;
    private List<String> unavailableTagIds;
    private String tagMembershipVersion;
    private String name;
    private Boolean enabled;
    private GitHubAutomationType type;
    private Boolean requireActorWritePermission;
    private Boolean continuousHistory;
    private GitHubAutomationTriggers triggers;
    private String prompt;
    private List<String> tools;
    private String model;
    private String reasoningEffort;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubEditRepoAutomationResponseCreatedBy createdBy;

    private GitHubEditRepoAutomationResponseBuilder() {}

    public static GitHubEditRepoAutomationResponseBuilder builder() {
        return new GitHubEditRepoAutomationResponseBuilder();
    }

    public static GitHubEditRepoAutomationResponseBuilder builder(final GitHubEditRepoAutomationResponse from) {
        return new GitHubEditRepoAutomationResponseBuilder()
                .id(from.id())
                .tagIds(from.tagIds())
                .unavailableTagIds(from.unavailableTagIds())
                .tagMembershipVersion(from.tagMembershipVersion())
                .name(from.name())
                .enabled(from.enabled())
                .type(from.type())
                .requireActorWritePermission(from.requireActorWritePermission())
                .continuousHistory(from.continuousHistory())
                .triggers(from.triggers())
                .prompt(from.prompt())
                .tools(from.tools())
                .model(from.model())
                .reasoningEffort(from.reasoningEffort())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .createdBy(from.createdBy());
    }

    public GitHubEditRepoAutomationResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder tagIds(final List<String> tagIds) {
        this.tagIds = tagIds;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder unavailableTagIds(final List<String> unavailableTagIds) {
        this.unavailableTagIds = unavailableTagIds;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder tagMembershipVersion(final String tagMembershipVersion) {
        this.tagMembershipVersion = tagMembershipVersion;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder type(final GitHubAutomationType type) {
        this.type = type;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder continuousHistory(final Boolean continuousHistory) {
        this.continuousHistory = continuousHistory;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder triggers(final GitHubAutomationTriggers triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder reasoningEffort(final String reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubEditRepoAutomationResponseBuilder createdBy(final GitHubEditRepoAutomationResponseCreatedBy createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubEditRepoAutomationResponse build() {
        return new GitHubEditRepoAutomationResponse(id, tagIds, unavailableTagIds, tagMembershipVersion, name, enabled, type, requireActorWritePermission, continuousHistory, triggers, prompt, tools, model, reasoningEffort, createdAt, updatedAt, createdBy);
    }
}
