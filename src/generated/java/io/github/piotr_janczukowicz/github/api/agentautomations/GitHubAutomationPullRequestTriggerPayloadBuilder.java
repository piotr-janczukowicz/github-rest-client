package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestTriggerPayloadBuilder {

    private String query;
    private List<String> paths;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestTriggerPayloadBuilder() {}

    public static GitHubAutomationPullRequestTriggerPayloadBuilder builder() {
        return new GitHubAutomationPullRequestTriggerPayloadBuilder();
    }

    public static GitHubAutomationPullRequestTriggerPayloadBuilder builder(final GitHubAutomationPullRequestTriggerPayload from) {
        return new GitHubAutomationPullRequestTriggerPayloadBuilder()
                .query(from.query())
                .paths(from.paths())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestTriggerPayloadBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestTriggerPayload build() {
        return new GitHubAutomationPullRequestTriggerPayload(query, paths, writeScope, allowCopilotTriggers);
    }
}
