package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationCompletedTriggerBuilder {

    private List<String> automationIds;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationCompletedTriggerBuilder() {}

    public static GitHubAutomationCompletedTriggerBuilder builder() {
        return new GitHubAutomationCompletedTriggerBuilder();
    }

    public static GitHubAutomationCompletedTriggerBuilder builder(final GitHubAutomationCompletedTrigger from) {
        return new GitHubAutomationCompletedTriggerBuilder()
                .automationIds(from.automationIds())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationCompletedTriggerBuilder automationIds(final List<String> automationIds) {
        this.automationIds = automationIds;
        return this;
    }

    public GitHubAutomationCompletedTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationCompletedTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationCompletedTrigger build() {
        return new GitHubAutomationCompletedTrigger(automationIds, writeScope, allowCopilotTriggers);
    }
}
