package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationFailedTriggerPayloadBuilder {

    private List<String> automationIds;
    private List<GitHubAutomationFailedReasonInput> reasons;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationFailedTriggerPayloadBuilder() {}

    public static GitHubAutomationFailedTriggerPayloadBuilder builder() {
        return new GitHubAutomationFailedTriggerPayloadBuilder();
    }

    public static GitHubAutomationFailedTriggerPayloadBuilder builder(final GitHubAutomationFailedTriggerPayload from) {
        return new GitHubAutomationFailedTriggerPayloadBuilder()
                .automationIds(from.automationIds())
                .reasons(from.reasons())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationFailedTriggerPayloadBuilder automationIds(final List<String> automationIds) {
        this.automationIds = automationIds;
        return this;
    }

    public GitHubAutomationFailedTriggerPayloadBuilder reasons(final List<GitHubAutomationFailedReasonInput> reasons) {
        this.reasons = reasons;
        return this;
    }

    public GitHubAutomationFailedTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationFailedTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationFailedTriggerPayload build() {
        return new GitHubAutomationFailedTriggerPayload(automationIds, reasons, writeScope, allowCopilotTriggers);
    }
}
