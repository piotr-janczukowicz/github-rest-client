package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListWorkflowRunsForRepoFilterBuilder {

    private String actor;
    private String branch;
    private String event;
    private GitHubWorkflowRunStatus status;
    private Instant created;
    private Boolean excludePullRequests;
    private Long checkSuiteId;
    private String headSha;

    private GitHubListWorkflowRunsForRepoFilterBuilder() {}

    public static GitHubListWorkflowRunsForRepoFilterBuilder builder() {
        return new GitHubListWorkflowRunsForRepoFilterBuilder();
    }

    public static GitHubListWorkflowRunsForRepoFilterBuilder builder(final GitHubListWorkflowRunsForRepoFilter from) {
        return new GitHubListWorkflowRunsForRepoFilterBuilder()
                .actor(from.actor())
                .branch(from.branch())
                .event(from.event())
                .status(from.status())
                .created(from.created())
                .excludePullRequests(from.excludePullRequests())
                .checkSuiteId(from.checkSuiteId())
                .headSha(from.headSha());
    }

    public GitHubListWorkflowRunsForRepoFilterBuilder actor(final String actor) {
        this.actor = actor;
        return this;
    }

    public GitHubListWorkflowRunsForRepoFilterBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubListWorkflowRunsForRepoFilterBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubListWorkflowRunsForRepoFilterBuilder status(final GitHubWorkflowRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubListWorkflowRunsForRepoFilterBuilder created(final Instant created) {
        this.created = created;
        return this;
    }

    public GitHubListWorkflowRunsForRepoFilterBuilder excludePullRequests(final Boolean excludePullRequests) {
        this.excludePullRequests = excludePullRequests;
        return this;
    }

    public GitHubListWorkflowRunsForRepoFilterBuilder checkSuiteId(final Long checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubListWorkflowRunsForRepoFilterBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubListWorkflowRunsForRepoFilter build() {
        return new GitHubListWorkflowRunsForRepoFilter(actor, branch, event, status, created, excludePullRequests, checkSuiteId, headSha);
    }
}
