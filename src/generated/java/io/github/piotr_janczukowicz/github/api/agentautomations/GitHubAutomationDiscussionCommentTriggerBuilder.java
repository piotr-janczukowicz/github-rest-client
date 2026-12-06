package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationDiscussionCommentTriggerBuilder {

    private List<GitHubAutomationDiscussionCommentCommentType> commentTypes;
    private List<String> categories;
    private String bodySubstring;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationDiscussionCommentTriggerBuilder() {}

    public static GitHubAutomationDiscussionCommentTriggerBuilder builder() {
        return new GitHubAutomationDiscussionCommentTriggerBuilder();
    }

    public static GitHubAutomationDiscussionCommentTriggerBuilder builder(final GitHubAutomationDiscussionCommentTrigger from) {
        return new GitHubAutomationDiscussionCommentTriggerBuilder()
                .commentTypes(from.commentTypes())
                .categories(from.categories())
                .bodySubstring(from.bodySubstring())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationDiscussionCommentTriggerBuilder commentTypes(final List<GitHubAutomationDiscussionCommentCommentType> commentTypes) {
        this.commentTypes = commentTypes;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerBuilder categories(final List<String> categories) {
        this.categories = categories;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerBuilder bodySubstring(final String bodySubstring) {
        this.bodySubstring = bodySubstring;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationDiscussionCommentTrigger build() {
        return new GitHubAutomationDiscussionCommentTrigger(commentTypes, categories, bodySubstring, writeScope, allowCopilotTriggers);
    }
}
