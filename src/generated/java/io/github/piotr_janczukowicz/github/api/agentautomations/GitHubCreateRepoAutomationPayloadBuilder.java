package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateRepoAutomationPayloadBuilder {

    private String name;
    private GitHubAutomationTriggerPayload triggers;
    private String prompt;
    private String model;
    private GitHubAutomationReasoningEffort reasoningEffort;
    private List<String> tools;
    private Boolean enabled;
    private GitHubCreateRepoAutomationType type;
    private Boolean requireActorWritePermission;
    private Boolean continuousHistory;

    private GitHubCreateRepoAutomationPayloadBuilder() {}

    public static GitHubCreateRepoAutomationPayloadBuilder builder() {
        return new GitHubCreateRepoAutomationPayloadBuilder();
    }

    public static GitHubCreateRepoAutomationPayloadBuilder builder(final GitHubCreateRepoAutomationPayload from) {
        return new GitHubCreateRepoAutomationPayloadBuilder()
                .name(from.name())
                .triggers(from.triggers())
                .prompt(from.prompt())
                .model(from.model())
                .reasoningEffort(from.reasoningEffort())
                .tools(from.tools())
                .enabled(from.enabled())
                .type(from.type())
                .requireActorWritePermission(from.requireActorWritePermission())
                .continuousHistory(from.continuousHistory());
    }

    public GitHubCreateRepoAutomationPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder triggers(final GitHubAutomationTriggerPayload triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder reasoningEffort(final GitHubAutomationReasoningEffort reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder type(final GitHubCreateRepoAutomationType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubCreateRepoAutomationPayloadBuilder continuousHistory(final Boolean continuousHistory) {
        this.continuousHistory = continuousHistory;
        return this;
    }

    public GitHubCreateRepoAutomationPayload build() {
        return new GitHubCreateRepoAutomationPayload(name, triggers, prompt, model, reasoningEffort, tools, enabled, type, requireActorWritePermission, continuousHistory);
    }
}
