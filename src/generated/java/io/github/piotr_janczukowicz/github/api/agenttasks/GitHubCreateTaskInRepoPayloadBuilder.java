package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoPayloadBuilder {

    private String prompt;
    private String model;
    private String customAgent;
    private Boolean createPullRequest;
    private String baseRef;
    private String headRef;

    private GitHubCreateTaskInRepoPayloadBuilder() {}

    public static GitHubCreateTaskInRepoPayloadBuilder builder() {
        return new GitHubCreateTaskInRepoPayloadBuilder();
    }

    public static GitHubCreateTaskInRepoPayloadBuilder builder(final GitHubCreateTaskInRepoPayload from) {
        return new GitHubCreateTaskInRepoPayloadBuilder()
                .prompt(from.prompt())
                .model(from.model())
                .customAgent(from.customAgent())
                .createPullRequest(from.createPullRequest())
                .baseRef(from.baseRef())
                .headRef(from.headRef());
    }

    public GitHubCreateTaskInRepoPayloadBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitHubCreateTaskInRepoPayloadBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubCreateTaskInRepoPayloadBuilder customAgent(final String customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubCreateTaskInRepoPayloadBuilder createPullRequest(final Boolean createPullRequest) {
        this.createPullRequest = createPullRequest;
        return this;
    }

    public GitHubCreateTaskInRepoPayloadBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubCreateTaskInRepoPayloadBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubCreateTaskInRepoPayload build() {
        return new GitHubCreateTaskInRepoPayload(prompt, model, customAgent, createPullRequest, baseRef, headRef);
    }
}
