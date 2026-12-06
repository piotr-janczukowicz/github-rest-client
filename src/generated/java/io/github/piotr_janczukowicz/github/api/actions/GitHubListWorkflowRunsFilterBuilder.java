package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListWorkflowRunsFilterBuilder {

    private String actor;
    private String branch;
    private String event;
    private GitHubWorkflowRunStatus status;
    private Instant created;
    private Boolean excludePullRequests;
    private Long checkSuiteId;
    private String headSha;

    private GitHubListWorkflowRunsFilterBuilder() {}

    public static GitHubListWorkflowRunsFilterBuilder builder() {
        return new GitHubListWorkflowRunsFilterBuilder();
    }

    public static GitHubListWorkflowRunsFilterBuilder builder(final GitHubListWorkflowRunsFilter from) {
        return new GitHubListWorkflowRunsFilterBuilder()
                .actor(from.actor())
                .branch(from.branch())
                .event(from.event())
                .status(from.status())
                .created(from.created())
                .excludePullRequests(from.excludePullRequests())
                .checkSuiteId(from.checkSuiteId())
                .headSha(from.headSha());
    }

    public GitHubListWorkflowRunsFilterBuilder actor(final String actor) {
        this.actor = actor;
        return this;
    }

    public GitHubListWorkflowRunsFilterBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubListWorkflowRunsFilterBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubListWorkflowRunsFilterBuilder status(final GitHubWorkflowRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubListWorkflowRunsFilterBuilder created(final Instant created) {
        this.created = created;
        return this;
    }

    public GitHubListWorkflowRunsFilterBuilder excludePullRequests(final Boolean excludePullRequests) {
        this.excludePullRequests = excludePullRequests;
        return this;
    }

    public GitHubListWorkflowRunsFilterBuilder checkSuiteId(final Long checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubListWorkflowRunsFilterBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubListWorkflowRunsFilter build() {
        return new GitHubListWorkflowRunsFilter(actor, branch, event, status, created, excludePullRequests, checkSuiteId, headSha);
    }
}
