package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationAlertTriggerPayloadBuilder {

    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationAlertTriggerPayloadBuilder() {}

    public static GitHubAutomationAlertTriggerPayloadBuilder builder() {
        return new GitHubAutomationAlertTriggerPayloadBuilder();
    }

    public static GitHubAutomationAlertTriggerPayloadBuilder builder(final GitHubAutomationAlertTriggerPayload from) {
        return new GitHubAutomationAlertTriggerPayloadBuilder()
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationAlertTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationAlertTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationAlertTriggerPayload build() {
        return new GitHubAutomationAlertTriggerPayload(writeScope, allowCopilotTriggers);
    }
}
