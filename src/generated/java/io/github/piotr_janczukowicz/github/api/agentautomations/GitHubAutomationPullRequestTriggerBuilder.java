package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestTriggerBuilder {

    private String query;
    private List<String> paths;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestTriggerBuilder() {}

    public static GitHubAutomationPullRequestTriggerBuilder builder() {
        return new GitHubAutomationPullRequestTriggerBuilder();
    }

    public static GitHubAutomationPullRequestTriggerBuilder builder(final GitHubAutomationPullRequestTrigger from) {
        return new GitHubAutomationPullRequestTriggerBuilder()
                .query(from.query())
                .paths(from.paths())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestTriggerBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestTrigger build() {
        return new GitHubAutomationPullRequestTrigger(query, paths, writeScope, allowCopilotTriggers);
    }
}
