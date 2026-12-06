package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestCommentTriggerBuilder {

    private List<GitHubAutomationPullRequestCommentCommentType> commentTypes;
    private String query;
    private List<String> paths;
    private String bodySubstring;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestCommentTriggerBuilder() {}

    public static GitHubAutomationPullRequestCommentTriggerBuilder builder() {
        return new GitHubAutomationPullRequestCommentTriggerBuilder();
    }

    public static GitHubAutomationPullRequestCommentTriggerBuilder builder(final GitHubAutomationPullRequestCommentTrigger from) {
        return new GitHubAutomationPullRequestCommentTriggerBuilder()
                .commentTypes(from.commentTypes())
                .query(from.query())
                .paths(from.paths())
                .bodySubstring(from.bodySubstring())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestCommentTriggerBuilder commentTypes(final List<GitHubAutomationPullRequestCommentCommentType> commentTypes) {
        this.commentTypes = commentTypes;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerBuilder bodySubstring(final String bodySubstring) {
        this.bodySubstring = bodySubstring;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestCommentTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestCommentTrigger build() {
        return new GitHubAutomationPullRequestCommentTrigger(commentTypes, query, paths, bodySubstring, writeScope, allowCopilotTriggers);
    }
}
