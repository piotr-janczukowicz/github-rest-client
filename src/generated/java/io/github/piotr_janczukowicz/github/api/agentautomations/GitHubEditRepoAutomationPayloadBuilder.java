package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEditRepoAutomationPayloadBuilder {

    private String name;
    private Boolean enabled;
    private Boolean requireActorWritePermission;
    private Boolean continuousHistory;
    private String model;
    private GitHubAutomationReasoningEffort reasoningEffort;
    private GitHubAutomationTriggerPayload triggers;
    private String prompt;
    private List<String> tools;

    private GitHubEditRepoAutomationPayloadBuilder() {}

    public static GitHubEditRepoAutomationPayloadBuilder builder() {
        return new GitHubEditRepoAutomationPayloadBuilder();
    }

    public static GitHubEditRepoAutomationPayloadBuilder builder(final GitHubEditRepoAutomationPayload from) {
        return new GitHubEditRepoAutomationPayloadBuilder()
                .name(from.name())
                .enabled(from.enabled())
                .requireActorWritePermission(from.requireActorWritePermission())
                .continuousHistory(from.continuousHistory())
                .model(from.model())
                .reasoningEffort(from.reasoningEffort())
                .triggers(from.triggers())
                .prompt(from.prompt())
                .tools(from.tools());
    }

    public GitHubEditRepoAutomationPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEditRepoAutomationPayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubEditRepoAutomationPayloadBuilder requireActorWritePermission(final Boolean requireActorWritePermission) {
        this.requireActorWritePermission = requireActorWritePermission;
        return this;
    }

    public GitHubEditRepoAutomationPayloadBuilder continuousHistory(final Boolean continuousHistory) {
        this.continuousHistory = continuousHistory;
        return this;
    }

    public GitHubEditRepoAutomationPayloadBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubEditRepoAutomationPayloadBuilder reasoningEffort(final GitHubAutomationReasoningEffort reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public GitHubEditRepoAutomationPayloadBuilder triggers(final GitHubAutomationTriggerPayload triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitHubEditRepoAutomationPayloadBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubEditRepoAutomationPayloadBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubEditRepoAutomationPayload build() {
        return new GitHubEditRepoAutomationPayload(name, enabled, requireActorWritePermission, continuousHistory, model, reasoningEffort, triggers, prompt, tools);
    }
}
