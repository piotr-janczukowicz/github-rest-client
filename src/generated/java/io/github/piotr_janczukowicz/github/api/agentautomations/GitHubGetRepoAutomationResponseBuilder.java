package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGetRepoAutomationResponseBuilder {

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
    private GitHubGetRepoAutomationResponseCreatedBy createdBy;

    private GitHubGetRepoAutomationResponseBuilder() {}

    public static GitHubGetRepoAutomationResponseBuilder builder() {
        return new GitHubGetRepoAutomationResponseBuilder();
    }

    public static GitHubGetRepoAutomationResponseBuilder builder(final GitHubGetRepoAutomationResponse from) {
        return new GitHubGetRepoAutomationResponseBuilder()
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

    public GitHubGetRepoAutomationResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder tagIds(final List<String> tagIds) {
        this.tagIds = tagIds;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder unavailableTagIds(final List<String> unavailableTagIds) {
        this.unavailableTagIds = unavailableTagIds;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder tagMembershipVersion(final String tagMembershipVersion) {
        this.tagMembershipVersion = tagMembershipVersion;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder type(final GitHubAutomationType type) {
        this.type = type;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder continuousHistory(final Boolean continuousHistory) {
        this.continuousHistory = continuousHistory;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder triggers(final GitHubAutomationTriggers triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder reasoningEffort(final String reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetRepoAutomationResponseBuilder createdBy(final GitHubGetRepoAutomationResponseCreatedBy createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubGetRepoAutomationResponse build() {
        return new GitHubGetRepoAutomationResponse(id, tagIds, unavailableTagIds, tagMembershipVersion, name, enabled, type, requireActorWritePermission, continuousHistory, triggers, prompt, tools, model, reasoningEffort, createdAt, updatedAt, createdBy);
    }
}
