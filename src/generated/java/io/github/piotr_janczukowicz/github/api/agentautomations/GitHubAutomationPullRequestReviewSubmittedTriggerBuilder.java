package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestReviewSubmittedTriggerBuilder {

    private String query;
    private List<String> paths;
    private List<GitHubAutomationPullRequestReviewSubmittedState> states;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestReviewSubmittedTriggerBuilder() {}

    public static GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder() {
        return new GitHubAutomationPullRequestReviewSubmittedTriggerBuilder();
    }

    public static GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder(final GitHubAutomationPullRequestReviewSubmittedTrigger from) {
        return new GitHubAutomationPullRequestReviewSubmittedTriggerBuilder()
                .query(from.query())
                .paths(from.paths())
                .states(from.states())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerBuilder states(final List<GitHubAutomationPullRequestReviewSubmittedState> states) {
        this.states = states;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestReviewSubmittedTrigger build() {
        return new GitHubAutomationPullRequestReviewSubmittedTrigger(query, paths, states, writeScope, allowCopilotTriggers);
    }
}
