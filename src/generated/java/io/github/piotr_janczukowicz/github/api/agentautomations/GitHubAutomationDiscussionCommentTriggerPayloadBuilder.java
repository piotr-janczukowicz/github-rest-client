package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationDiscussionCommentTriggerPayloadBuilder {

    private List<GitHubAutomationDiscussionCommentCommentTypeInput> commentTypes;
    private List<String> categories;
    private String bodySubstring;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationDiscussionCommentTriggerPayloadBuilder() {}

    public static GitHubAutomationDiscussionCommentTriggerPayloadBuilder builder() {
        return new GitHubAutomationDiscussionCommentTriggerPayloadBuilder();
    }

    public static GitHubAutomationDiscussionCommentTriggerPayloadBuilder builder(final GitHubAutomationDiscussionCommentTriggerPayload from) {
        return new GitHubAutomationDiscussionCommentTriggerPayloadBuilder()
                .commentTypes(from.commentTypes())
                .categories(from.categories())
                .bodySubstring(from.bodySubstring())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationDiscussionCommentTriggerPayloadBuilder commentTypes(final List<GitHubAutomationDiscussionCommentCommentTypeInput> commentTypes) {
        this.commentTypes = commentTypes;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerPayloadBuilder categories(final List<String> categories) {
        this.categories = categories;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerPayloadBuilder bodySubstring(final String bodySubstring) {
        this.bodySubstring = bodySubstring;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationDiscussionCommentTriggerPayload build() {
        return new GitHubAutomationDiscussionCommentTriggerPayload(commentTypes, categories, bodySubstring, writeScope, allowCopilotTriggers);
    }
}
