package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRepoAutomationTaskResponseBuilder {

    private String taskId;
    private String automationId;
    private GitHubCreateRepoAutomationTaskResponseEvent event;

    private GitHubCreateRepoAutomationTaskResponseBuilder() {}

    public static GitHubCreateRepoAutomationTaskResponseBuilder builder() {
        return new GitHubCreateRepoAutomationTaskResponseBuilder();
    }

    public static GitHubCreateRepoAutomationTaskResponseBuilder builder(final GitHubCreateRepoAutomationTaskResponse from) {
        return new GitHubCreateRepoAutomationTaskResponseBuilder()
                .taskId(from.taskId())
                .automationId(from.automationId())
                .event(from.event());
    }

    public GitHubCreateRepoAutomationTaskResponseBuilder taskId(final String taskId) {
        this.taskId = taskId;
        return this;
    }

    public GitHubCreateRepoAutomationTaskResponseBuilder automationId(final String automationId) {
        this.automationId = automationId;
        return this;
    }

    public GitHubCreateRepoAutomationTaskResponseBuilder event(final GitHubCreateRepoAutomationTaskResponseEvent event) {
        this.event = event;
        return this;
    }

    public GitHubCreateRepoAutomationTaskResponse build() {
        return new GitHubCreateRepoAutomationTaskResponse(taskId, automationId, event);
    }
}
