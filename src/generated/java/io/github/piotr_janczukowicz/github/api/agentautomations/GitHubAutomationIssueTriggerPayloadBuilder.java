package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationIssueTriggerPayloadBuilder {

    private String query;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIssueTriggerPayloadBuilder() {}

    public static GitHubAutomationIssueTriggerPayloadBuilder builder() {
        return new GitHubAutomationIssueTriggerPayloadBuilder();
    }

    public static GitHubAutomationIssueTriggerPayloadBuilder builder(final GitHubAutomationIssueTriggerPayload from) {
        return new GitHubAutomationIssueTriggerPayloadBuilder()
                .query(from.query())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIssueTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationIssueTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIssueTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIssueTriggerPayload build() {
        return new GitHubAutomationIssueTriggerPayload(query, writeScope, allowCopilotTriggers);
    }
}
