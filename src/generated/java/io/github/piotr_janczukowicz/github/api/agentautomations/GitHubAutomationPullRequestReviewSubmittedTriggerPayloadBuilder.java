package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder {

    private String query;
    private List<String> paths;
    private List<GitHubAutomationPullRequestReviewSubmittedStateInput> states;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder() {}

    public static GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder() {
        return new GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder();
    }

    public static GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder(final GitHubAutomationPullRequestReviewSubmittedTriggerPayload from) {
        return new GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder()
                .query(from.query())
                .paths(from.paths())
                .states(from.states())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder states(final List<GitHubAutomationPullRequestReviewSubmittedStateInput> states) {
        this.states = states;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerPayload build() {
        return new GitHubAutomationPullRequestReviewSubmittedTriggerPayload(query, paths, states, writeScope, allowCopilotTriggers);
    }
}
