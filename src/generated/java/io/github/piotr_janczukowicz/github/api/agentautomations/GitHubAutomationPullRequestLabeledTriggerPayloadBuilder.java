package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestLabeledTriggerPayloadBuilder {

    private String query;
    private List<String> paths;
    private List<String> labels;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestLabeledTriggerPayloadBuilder() {}

    public static GitHubAutomationPullRequestLabeledTriggerPayloadBuilder builder() {
        return new GitHubAutomationPullRequestLabeledTriggerPayloadBuilder();
    }

    public static GitHubAutomationPullRequestLabeledTriggerPayloadBuilder builder(final GitHubAutomationPullRequestLabeledTriggerPayload from) {
        return new GitHubAutomationPullRequestLabeledTriggerPayloadBuilder()
                .query(from.query())
                .paths(from.paths())
                .labels(from.labels())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestLabeledTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerPayloadBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestLabeledTriggerPayload build() {
        return new GitHubAutomationPullRequestLabeledTriggerPayload(query, paths, labels, writeScope, allowCopilotTriggers);
    }
}
