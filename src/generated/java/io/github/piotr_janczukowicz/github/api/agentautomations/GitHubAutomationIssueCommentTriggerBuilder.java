package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationIssueCommentTriggerBuilder {

    private String query;
    private String bodySubstring;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIssueCommentTriggerBuilder() {}

    public static GitHubAutomationIssueCommentTriggerBuilder builder() {
        return new GitHubAutomationIssueCommentTriggerBuilder();
    }

    public static GitHubAutomationIssueCommentTriggerBuilder builder(final GitHubAutomationIssueCommentTrigger from) {
        return new GitHubAutomationIssueCommentTriggerBuilder()
                .query(from.query())
                .bodySubstring(from.bodySubstring())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIssueCommentTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationIssueCommentTriggerBuilder bodySubstring(final String bodySubstring) {
        this.bodySubstring = bodySubstring;
        return this;
    }

    public GitHubAutomationIssueCommentTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIssueCommentTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIssueCommentTrigger build() {
        return new GitHubAutomationIssueCommentTrigger(query, bodySubstring, writeScope, allowCopilotTriggers);
    }
}
