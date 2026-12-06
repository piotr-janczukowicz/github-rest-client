package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestCommentTriggerPayloadBuilder {

    private List<GitHubAutomationPullRequestCommentCommentTypeInput> commentTypes;
    private String query;
    private List<String> paths;
    private String bodySubstring;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestCommentTriggerPayloadBuilder() {}

    public static GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder() {
        return new GitHubAutomationPullRequestCommentTriggerPayloadBuilder();
    }

    public static GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder(final GitHubAutomationPullRequestCommentTriggerPayload from) {
        return new GitHubAutomationPullRequestCommentTriggerPayloadBuilder()
                .commentTypes(from.commentTypes())
                .query(from.query())
                .paths(from.paths())
                .bodySubstring(from.bodySubstring())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestCommentTriggerPayloadBuilder commentTypes(final List<GitHubAutomationPullRequestCommentCommentTypeInput> commentTypes) {
        this.commentTypes = commentTypes;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerPayloadBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerPayloadBuilder bodySubstring(final String bodySubstring) {
        this.bodySubstring = bodySubstring;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerPayload build() {
        return new GitHubAutomationPullRequestCommentTriggerPayload(commentTypes, query, paths, bodySubstring, writeScope, allowCopilotTriggers);
    }
}
