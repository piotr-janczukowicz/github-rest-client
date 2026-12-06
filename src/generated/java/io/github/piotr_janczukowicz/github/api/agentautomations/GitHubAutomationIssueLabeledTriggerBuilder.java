package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationIssueLabeledTriggerBuilder {

    private String query;
    private List<String> labels;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIssueLabeledTriggerBuilder() {}

    public static GitHubAutomationIssueLabeledTriggerBuilder builder() {
        return new GitHubAutomationIssueLabeledTriggerBuilder();
    }

    public static GitHubAutomationIssueLabeledTriggerBuilder builder(final GitHubAutomationIssueLabeledTrigger from) {
        return new GitHubAutomationIssueLabeledTriggerBuilder()
                .query(from.query())
                .labels(from.labels())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIssueLabeledTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationIssueLabeledTriggerBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAutomationIssueLabeledTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIssueLabeledTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIssueLabeledTrigger build() {
        return new GitHubAutomationIssueLabeledTrigger(query, labels, writeScope, allowCopilotTriggers);
    }
}
