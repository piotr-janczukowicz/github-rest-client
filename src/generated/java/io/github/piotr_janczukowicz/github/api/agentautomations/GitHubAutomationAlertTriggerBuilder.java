package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationAlertTriggerBuilder {

    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationAlertTriggerBuilder() {}

    public static GitHubAutomationAlertTriggerBuilder builder() {
        return new GitHubAutomationAlertTriggerBuilder();
    }

    public static GitHubAutomationAlertTriggerBuilder builder(final GitHubAutomationAlertTrigger from) {
        return new GitHubAutomationAlertTriggerBuilder()
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationAlertTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationAlertTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationAlertTrigger build() {
        return new GitHubAutomationAlertTrigger(writeScope, allowCopilotTriggers);
    }
}
