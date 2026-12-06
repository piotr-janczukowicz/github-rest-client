package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationDiscussionTriggerPayloadBuilder {

    private List<String> categories;
    private String bodySubstring;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationDiscussionTriggerPayloadBuilder() {}

    public static GitHubAutomationDiscussionTriggerPayloadBuilder builder() {
        return new GitHubAutomationDiscussionTriggerPayloadBuilder();
    }

    public static GitHubAutomationDiscussionTriggerPayloadBuilder builder(final GitHubAutomationDiscussionTriggerPayload from) {
        return new GitHubAutomationDiscussionTriggerPayloadBuilder()
                .categories(from.categories())
                .bodySubstring(from.bodySubstring())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationDiscussionTriggerPayloadBuilder categories(final List<String> categories) {
        this.categories = categories;
        return this;
    }

    public GitHubAutomationDiscussionTriggerPayloadBuilder bodySubstring(final String bodySubstring) {
        this.bodySubstring = bodySubstring;
        return this;
    }

    public GitHubAutomationDiscussionTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationDiscussionTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationDiscussionTriggerPayload build() {
        return new GitHubAutomationDiscussionTriggerPayload(categories, bodySubstring, writeScope, allowCopilotTriggers);
    }
}
