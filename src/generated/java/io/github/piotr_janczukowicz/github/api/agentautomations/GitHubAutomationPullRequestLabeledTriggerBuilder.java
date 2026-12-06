package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestLabeledTriggerBuilder {

    private String query;
    private List<String> paths;
    private List<String> labels;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestLabeledTriggerBuilder() {}

    public static GitHubAutomationPullRequestLabeledTriggerBuilder builder() {
        return new GitHubAutomationPullRequestLabeledTriggerBuilder();
    }

    public static GitHubAutomationPullRequestLabeledTriggerBuilder builder(final GitHubAutomationPullRequestLabeledTrigger from) {
        return new GitHubAutomationPullRequestLabeledTriggerBuilder()
                .query(from.query())
                .paths(from.paths())
                .labels(from.labels())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestLabeledTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTrigger build() {
        return new GitHubAutomationPullRequestLabeledTrigger(query, paths, labels, writeScope, allowCopilotTriggers);
    }
}
