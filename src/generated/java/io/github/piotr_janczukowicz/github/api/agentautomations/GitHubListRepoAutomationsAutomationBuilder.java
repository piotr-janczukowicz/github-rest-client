package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubListRepoAutomationsAutomationBuilder {

    private List<String> tools;
    private String id;
    private List<String> tagIds;
    private List<String> unavailableTagIds;
    private String tagMembershipVersion;
    private String name;
    private Boolean enabled;
    private GitHubAutomationType type;
    private Boolean requireActorWritePermission;
    private String model;
    private String reasoningEffort;
    private GitHubAutomationTriggers triggers;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubListRepoAutomationsAutomationCreatedBy createdBy;

    private GitHubListRepoAutomationsAutomationBuilder() {}

    public static GitHubListRepoAutomationsAutomationBuilder builder() {
        return new GitHubListRepoAutomationsAutomationBuilder();
    }

    public static GitHubListRepoAutomationsAutomationBuilder builder(final GitHubListRepoAutomationsAutomation from) {
        return new GitHubListRepoAutomationsAutomationBuilder()
                .tools(from.tools())
                .id(from.id())
                .tagIds(from.tagIds())
                .unavailableTagIds(from.unavailableTagIds())
                .tagMembershipVersion(from.tagMembershipVersion())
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

    public GitHubListRepoAutomationsAutomationBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder tagIds(final List<String> tagIds) {
        this.tagIds = tagIds;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder unavailableTagIds(final List<String> unavailableTagIds) {
        this.unavailableTagIds = unavailableTagIds;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder tagMembershipVersion(final String tagMembershipVersion) {
        this.tagMembershipVersion = tagMembershipVersion;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder type(final GitHubAutomationType type) {
        this.type = type;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder reasoningEffort(final String reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder triggers(final GitHubAutomationTriggers triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubListRepoAutomationsAutomationBuilder createdBy(final GitHubListRepoAutomationsAutomationCreatedBy createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubListRepoAutomationsAutomation build() {
        return new GitHubListRepoAutomationsAutomation(tools, id, tagIds, unavailableTagIds, tagMembershipVersion, name, enabled, type, requireActorWritePermission, model, reasoningEffort, triggers, createdAt, updatedAt, createdBy);
    }
}
