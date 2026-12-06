package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationPullRequestAssignedTriggerPayloadBuilder {

    private String query;
    private List<String> paths;
    private List<String> assignees;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationPullRequestAssignedTriggerPayloadBuilder() {}

    public static GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder() {
        return new GitHubAutomationPullRequestAssignedTriggerPayloadBuilder();
    }

    public static GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder(final GitHubAutomationPullRequestAssignedTriggerPayload from) {
        return new GitHubAutomationPullRequestAssignedTriggerPayloadBuilder()
                .query(from.query())
                .paths(from.paths())
                .assignees(from.assignees())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationPullRequestAssignedTriggerPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerPayloadBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerPayloadBuilder assignees(final List<String> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationPullRequestAssignedTriggerPayload build() {
        return new GitHubAutomationPullRequestAssignedTriggerPayload(query, paths, assignees, writeScope, allowCopilotTriggers);
    }
}
