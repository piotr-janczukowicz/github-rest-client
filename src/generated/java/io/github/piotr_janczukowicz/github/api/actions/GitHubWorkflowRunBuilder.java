package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestMinimal;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWorkflowRunBuilder {

    private long id;
    private String name;
    private String nodeId;
    private Long checkSuiteId;
    private String checkSuiteNodeId;
    private String headBranch;
    private String headSha;
    private String path;
    private int runNumber;
    private Integer runAttempt;
    private List<GitHubReferencedWorkflow> referencedWorkflows;
    private String event;
    private GitHubCheckSuiteStatus status;
    private GitHubCheckSuiteConclusion conclusion;
    private long workflowId;
    private String url;
    private String htmlUrl;
    private List<GitHubPullRequestMinimal> pullRequests;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubSimpleUser actor;
    private GitHubSimpleUser triggeringActor;
    private Instant runStartedAt;
    private String jobsUrl;
    private String logsUrl;
    private String checkSuiteUrl;
    private String artifactsUrl;
    private String cancelUrl;
    private String rerunUrl;
    private String previousAttemptUrl;
    private String workflowUrl;
    private GitHubSimpleCommit headCommit;
    private GitHubMinimalRepository repository;
    private GitHubMinimalRepository headRepository;
    private Long headRepositoryId;
    private String displayTitle;

    private GitHubWorkflowRunBuilder() {}

    public static GitHubWorkflowRunBuilder builder() {
        return new GitHubWorkflowRunBuilder();
    }

    public static GitHubWorkflowRunBuilder builder(final GitHubWorkflowRun from) {
        return new GitHubWorkflowRunBuilder()
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .checkSuiteId(from.checkSuiteId())
                .checkSuiteNodeId(from.checkSuiteNodeId())
                .headBranch(from.headBranch())
                .headSha(from.headSha())
                .path(from.path())
                .runNumber(from.runNumber())
                .runAttempt(from.runAttempt())
                .referencedWorkflows(from.referencedWorkflows())
                .event(from.event())
                .status(from.status())
                .conclusion(from.conclusion())
                .workflowId(from.workflowId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .pullRequests(from.pullRequests())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .actor(from.actor())
                .triggeringActor(from.triggeringActor())
                .runStartedAt(from.runStartedAt())
                .jobsUrl(from.jobsUrl())
                .logsUrl(from.logsUrl())
                .checkSuiteUrl(from.checkSuiteUrl())
                .artifactsUrl(from.artifactsUrl())
                .cancelUrl(from.cancelUrl())
                .rerunUrl(from.rerunUrl())
                .previousAttemptUrl(from.previousAttemptUrl())
                .workflowUrl(from.workflowUrl())
                .headCommit(from.headCommit())
                .repository(from.repository())
                .headRepository(from.headRepository())
                .headRepositoryId(from.headRepositoryId())
                .displayTitle(from.displayTitle());
    }

    public GitHubWorkflowRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWorkflowRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWorkflowRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWorkflowRunBuilder checkSuiteId(final Long checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubWorkflowRunBuilder checkSuiteNodeId(final String checkSuiteNodeId) {
        this.checkSuiteNodeId = checkSuiteNodeId;
        return this;
    }

    public GitHubWorkflowRunBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubWorkflowRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWorkflowRunBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWorkflowRunBuilder runNumber(final int runNumber) {
        this.runNumber = runNumber;
        return this;
    }

    public GitHubWorkflowRunBuilder runAttempt(final Integer runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWorkflowRunBuilder referencedWorkflows(final List<GitHubReferencedWorkflow> referencedWorkflows) {
        this.referencedWorkflows = referencedWorkflows;
        return this;
    }

    public GitHubWorkflowRunBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubWorkflowRunBuilder status(final GitHubCheckSuiteStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWorkflowRunBuilder conclusion(final GitHubCheckSuiteConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWorkflowRunBuilder workflowId(final long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitHubWorkflowRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWorkflowRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder pullRequests(final List<GitHubPullRequestMinimal> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWorkflowRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWorkflowRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWorkflowRunBuilder actor(final GitHubSimpleUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubWorkflowRunBuilder triggeringActor(final GitHubSimpleUser triggeringActor) {
        this.triggeringActor = triggeringActor;
        return this;
    }

    public GitHubWorkflowRunBuilder runStartedAt(final Instant runStartedAt) {
        this.runStartedAt = runStartedAt;
        return this;
    }

    public GitHubWorkflowRunBuilder jobsUrl(final String jobsUrl) {
        this.jobsUrl = jobsUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder logsUrl(final String logsUrl) {
        this.logsUrl = logsUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder checkSuiteUrl(final String checkSuiteUrl) {
        this.checkSuiteUrl = checkSuiteUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder artifactsUrl(final String artifactsUrl) {
        this.artifactsUrl = artifactsUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder cancelUrl(final String cancelUrl) {
        this.cancelUrl = cancelUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder rerunUrl(final String rerunUrl) {
        this.rerunUrl = rerunUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder previousAttemptUrl(final String previousAttemptUrl) {
        this.previousAttemptUrl = previousAttemptUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder workflowUrl(final String workflowUrl) {
        this.workflowUrl = workflowUrl;
        return this;
    }

    public GitHubWorkflowRunBuilder headCommit(final GitHubSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWorkflowRunBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWorkflowRunBuilder headRepository(final GitHubMinimalRepository headRepository) {
        this.headRepository = headRepository;
        return this;
    }

    public GitHubWorkflowRunBuilder headRepositoryId(final Long headRepositoryId) {
        this.headRepositoryId = headRepositoryId;
        return this;
    }

    public GitHubWorkflowRunBuilder displayTitle(final String displayTitle) {
        this.displayTitle = displayTitle;
        return this;
    }

    public GitHubWorkflowRun build() {
        return new GitHubWorkflowRun(id, name, nodeId, checkSuiteId, checkSuiteNodeId, headBranch, headSha, path, runNumber, runAttempt, referencedWorkflows, event, status, conclusion, workflowId, url, htmlUrl, pullRequests, createdAt, updatedAt, actor, triggeringActor, runStartedAt, jobsUrl, logsUrl, checkSuiteUrl, artifactsUrl, cancelUrl, rerunUrl, previousAttemptUrl, workflowUrl, headCommit, repository, headRepository, headRepositoryId, displayTitle);
    }
}
