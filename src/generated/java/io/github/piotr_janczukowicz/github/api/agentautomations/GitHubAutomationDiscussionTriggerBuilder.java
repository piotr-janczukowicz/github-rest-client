package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationDiscussionTriggerBuilder {

    private List<String> categories;
    private String bodySubstring;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationDiscussionTriggerBuilder() {}

    public static GitHubAutomationDiscussionTriggerBuilder builder() {
        return new GitHubAutomationDiscussionTriggerBuilder();
    }

    public static GitHubAutomationDiscussionTriggerBuilder builder(final GitHubAutomationDiscussionTrigger from) {
        return new GitHubAutomationDiscussionTriggerBuilder()
                .categories(from.categories())
                .bodySubstring(from.bodySubstring())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationDiscussionTriggerBuilder categories(final List<String> categories) {
        this.categories = categories;
        return this;
    }

    public GitHubAutomationDiscussionTriggerBuilder bodySubstring(final String bodySubstring) {
        this.bodySubstring = bodySubstring;
        return this;
    }

    public GitHubAutomationDiscussionTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationDiscussionTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationDiscussionTrigger build() {
        return new GitHubAutomationDiscussionTrigger(categories, bodySubstring, writeScope, allowCopilotTriggers);
    }
}
