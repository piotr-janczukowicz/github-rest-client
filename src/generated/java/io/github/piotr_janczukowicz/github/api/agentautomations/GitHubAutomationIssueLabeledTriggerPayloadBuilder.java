package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationIssueLabeledTriggerPayloadBuilder {

    private String query;
    private List<String> labels;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIssueLabeledTriggerPayloadBuilder() {}

    public static GitHubAutomationIssueLabeledTriggerPayloadBuilder builder() {
        return new GitHubAutomationIssueLabeledTriggerPayloadBuilder();
    }

    public static GitHubAutomationIssueLabeledTriggerPayloadBuilder builder(final GitHubAutomationIssueLabeledTriggerPayload from) {
        return new GitHubAutomationIssueLabeledTriggerPayloadBuilder()
                .query(from.query())
                .labels(from.labels())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIssueLabeledTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationIssueLabeledTriggerPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAutomationIssueLabeledTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIssueLabeledTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIssueLabeledTriggerPayload build() {
        return new GitHubAutomationIssueLabeledTriggerPayload(query, labels, writeScope, allowCopilotTriggers);
    }
}
