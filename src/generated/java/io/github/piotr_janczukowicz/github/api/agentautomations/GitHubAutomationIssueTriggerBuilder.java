package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationIssueTriggerBuilder {

    private String query;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIssueTriggerBuilder() {}

    public static GitHubAutomationIssueTriggerBuilder builder() {
        return new GitHubAutomationIssueTriggerBuilder();
    }

    public static GitHubAutomationIssueTriggerBuilder builder(final GitHubAutomationIssueTrigger from) {
        return new GitHubAutomationIssueTriggerBuilder()
                .query(from.query())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIssueTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationIssueTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIssueTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIssueTrigger build() {
        return new GitHubAutomationIssueTrigger(query, writeScope, allowCopilotTriggers);
    }
}
