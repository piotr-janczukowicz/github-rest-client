package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCreateRepoAutomationResponseBuilder {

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
    private GitHubCreateRepoAutomationResponseCreatedBy createdBy;

    private GitHubCreateRepoAutomationResponseBuilder() {}

    public static GitHubCreateRepoAutomationResponseBuilder builder() {
        return new GitHubCreateRepoAutomationResponseBuilder();
    }

    public static GitHubCreateRepoAutomationResponseBuilder builder(final GitHubCreateRepoAutomationResponse from) {
        return new GitHubCreateRepoAutomationResponseBuilder()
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

    public GitHubCreateRepoAutomationResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder tagIds(final List<String> tagIds) {
        this.tagIds = tagIds;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder unavailableTagIds(final List<String> unavailableTagIds) {
        this.unavailableTagIds = unavailableTagIds;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder tagMembershipVersion(final String tagMembershipVersion) {
        this.tagMembershipVersion = tagMembershipVersion;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder type(final GitHubAutomationType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder continuousHistory(final Boolean continuousHistory) {
        this.continuousHistory = continuousHistory;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder triggers(final GitHubAutomationTriggers triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder reasoningEffort(final String reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCreateRepoAutomationResponseBuilder createdBy(final GitHubCreateRepoAutomationResponseCreatedBy createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubCreateRepoAutomationResponse build() {
        return new GitHubCreateRepoAutomationResponse(id, tagIds, unavailableTagIds, tagMembershipVersion, name, enabled, type, requireActorWritePermission, continuousHistory, triggers, prompt, tools, model, reasoningEffort, createdAt, updatedAt, createdBy);
    }
}
