package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationWorkflowRunTriggerPayloadBuilder {

    private List<String> workflows;
    private List<GitHubAutomationWorkflowRunConclusionInput> conclusions;
    private String query;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationWorkflowRunTriggerPayloadBuilder() {}

    public static GitHubAutomationWorkflowRunTriggerPayloadBuilder builder() {
        return new GitHubAutomationWorkflowRunTriggerPayloadBuilder();
    }

    public static GitHubAutomationWorkflowRunTriggerPayloadBuilder builder(final GitHubAutomationWorkflowRunTriggerPayload from) {
        return new GitHubAutomationWorkflowRunTriggerPayloadBuilder()
                .workflows(from.workflows())
                .conclusions(from.conclusions())
                .query(from.query())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationWorkflowRunTriggerPayloadBuilder workflows(final List<String> workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerPayloadBuilder conclusions(final List<GitHubAutomationWorkflowRunConclusionInput> conclusions) {
        this.conclusions = conclusions;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationWorkflowRunTriggerPayload build() {
        return new GitHubAutomationWorkflowRunTriggerPayload(workflows, conclusions, query, writeScope, allowCopilotTriggers);
    }
}
