package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationWorkflowRunTriggerBuilder {

    private List<String> workflows;
    private List<GitHubAutomationWorkflowRunConclusion> conclusions;
    private String query;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationWorkflowRunTriggerBuilder() {}

    public static GitHubAutomationWorkflowRunTriggerBuilder builder() {
        return new GitHubAutomationWorkflowRunTriggerBuilder();
    }

    public static GitHubAutomationWorkflowRunTriggerBuilder builder(final GitHubAutomationWorkflowRunTrigger from) {
        return new GitHubAutomationWorkflowRunTriggerBuilder()
                .workflows(from.workflows())
                .conclusions(from.conclusions())
                .query(from.query())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationWorkflowRunTriggerBuilder workflows(final List<String> workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerBuilder conclusions(final List<GitHubAutomationWorkflowRunConclusion> conclusions) {
        this.conclusions = conclusions;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationWorkflowRunTrigger build() {
        return new GitHubAutomationWorkflowRunTrigger(workflows, conclusions, query, writeScope, allowCopilotTriggers);
    }
}
