package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationIssueCommentTriggerPayloadBuilder {

    private String query;
    private String bodySubstring;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIssueCommentTriggerPayloadBuilder() {}

    public static GitHubAutomationIssueCommentTriggerPayloadBuilder builder() {
        return new GitHubAutomationIssueCommentTriggerPayloadBuilder();
    }

    public static GitHubAutomationIssueCommentTriggerPayloadBuilder builder(final GitHubAutomationIssueCommentTriggerPayload from) {
        return new GitHubAutomationIssueCommentTriggerPayloadBuilder()
                .query(from.query())
                .bodySubstring(from.bodySubstring())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIssueCommentTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationIssueCommentTriggerPayloadBuilder bodySubstring(final String bodySubstring) {
        this.bodySubstring = bodySubstring;
        return this;
    }

    public GitHubAutomationIssueCommentTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIssueCommentTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIssueCommentTriggerPayload build() {
        return new GitHubAutomationIssueCommentTriggerPayload(query, bodySubstring, writeScope, allowCopilotTriggers);
    }
}
