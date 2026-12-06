package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestAssignedTriggerBuilder {

    private String query;
    private List<String> paths;
    private List<String> assignees;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestAssignedTriggerBuilder() {}

    public static GitHubAutomationPullRequestAssignedTriggerBuilder builder() {
        return new GitHubAutomationPullRequestAssignedTriggerBuilder();
    }

    public static GitHubAutomationPullRequestAssignedTriggerBuilder builder(final GitHubAutomationPullRequestAssignedTrigger from) {
        return new GitHubAutomationPullRequestAssignedTriggerBuilder()
                .query(from.query())
                .paths(from.paths())
                .assignees(from.assignees())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestAssignedTriggerBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerBuilder assignees(final List<String> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTrigger build() {
        return new GitHubAutomationPullRequestAssignedTrigger(query, paths, assignees, writeScope, allowCopilotTriggers);
    }
}
