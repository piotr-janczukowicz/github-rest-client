package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationFailedTriggerBuilder {

    private List<String> automationIds;
    private List<GitHubAutomationFailedReason> reasons;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationFailedTriggerBuilder() {}

    public static GitHubAutomationFailedTriggerBuilder builder() {
        return new GitHubAutomationFailedTriggerBuilder();
    }

    public static GitHubAutomationFailedTriggerBuilder builder(final GitHubAutomationFailedTrigger from) {
        return new GitHubAutomationFailedTriggerBuilder()
                .automationIds(from.automationIds())
                .reasons(from.reasons())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationFailedTriggerBuilder automationIds(final List<String> automationIds) {
        this.automationIds = automationIds;
        return this;
    }

    public GitHubAutomationFailedTriggerBuilder reasons(final List<GitHubAutomationFailedReason> reasons) {
        this.reasons = reasons;
        return this;
    }

    public GitHubAutomationFailedTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationFailedTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationFailedTrigger build() {
        return new GitHubAutomationFailedTrigger(automationIds, reasons, writeScope, allowCopilotTriggers);
    }
}
