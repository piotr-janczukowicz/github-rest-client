package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationCompletedTriggerPayloadBuilder {

    private List<String> automationIds;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationCompletedTriggerPayloadBuilder() {}

    public static GitHubAutomationCompletedTriggerPayloadBuilder builder() {
        return new GitHubAutomationCompletedTriggerPayloadBuilder();
    }

    public static GitHubAutomationCompletedTriggerPayloadBuilder builder(final GitHubAutomationCompletedTriggerPayload from) {
        return new GitHubAutomationCompletedTriggerPayloadBuilder()
                .automationIds(from.automationIds())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationCompletedTriggerPayloadBuilder automationIds(final List<String> automationIds) {
        this.automationIds = automationIds;
        return this;
    }

    public GitHubAutomationCompletedTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationCompletedTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationCompletedTriggerPayload build() {
        return new GitHubAutomationCompletedTriggerPayload(automationIds, writeScope, allowCopilotTriggers);
    }
}
