package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationIssueAssignedTriggerPayloadBuilder {

    private String query;
    private List<String> assignees;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIssueAssignedTriggerPayloadBuilder() {}

    public static GitHubAutomationIssueAssignedTriggerPayloadBuilder builder() {
        return new GitHubAutomationIssueAssignedTriggerPayloadBuilder();
    }

    public static GitHubAutomationIssueAssignedTriggerPayloadBuilder builder(final GitHubAutomationIssueAssignedTriggerPayload from) {
        return new GitHubAutomationIssueAssignedTriggerPayloadBuilder()
                .query(from.query())
                .assignees(from.assignees())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIssueAssignedTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationIssueAssignedTriggerPayloadBuilder assignees(final List<String> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubAutomationIssueAssignedTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIssueAssignedTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIssueAssignedTriggerPayload build() {
        return new GitHubAutomationIssueAssignedTriggerPayload(query, assignees, writeScope, allowCopilotTriggers);
    }
}
