package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRepoAutomationTaskPayloadBuilder {

    private GitHubCreateRepoAutomationTaskEvent event;
    private String context;

    private GitHubCreateRepoAutomationTaskPayloadBuilder() {}

    public static GitHubCreateRepoAutomationTaskPayloadBuilder builder() {
        return new GitHubCreateRepoAutomationTaskPayloadBuilder();
    }

    public static GitHubCreateRepoAutomationTaskPayloadBuilder builder(final GitHubCreateRepoAutomationTaskPayload from) {
        return new GitHubCreateRepoAutomationTaskPayloadBuilder()
                .event(from.event())
                .context(from.context());
    }

    public GitHubCreateRepoAutomationTaskPayloadBuilder event(final GitHubCreateRepoAutomationTaskEvent event) {
        this.event = event;
        return this;
    }

    public GitHubCreateRepoAutomationTaskPayloadBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubCreateRepoAutomationTaskPayload build() {
        return new GitHubCreateRepoAutomationTaskPayload(event, context);
    }
}
