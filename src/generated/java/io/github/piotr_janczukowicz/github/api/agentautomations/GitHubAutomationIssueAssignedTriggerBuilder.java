package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationIssueAssignedTriggerBuilder {

    private String query;
    private List<String> assignees;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIssueAssignedTriggerBuilder() {}

    public static GitHubAutomationIssueAssignedTriggerBuilder builder() {
        return new GitHubAutomationIssueAssignedTriggerBuilder();
    }

    public static GitHubAutomationIssueAssignedTriggerBuilder builder(final GitHubAutomationIssueAssignedTrigger from) {
        return new GitHubAutomationIssueAssignedTriggerBuilder()
                .query(from.query())
                .assignees(from.assignees())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIssueAssignedTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationIssueAssignedTriggerBuilder assignees(final List<String> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubAutomationIssueAssignedTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIssueAssignedTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIssueAssignedTrigger build() {
        return new GitHubAutomationIssueAssignedTrigger(query, assignees, writeScope, allowCopilotTriggers);
    }
}
