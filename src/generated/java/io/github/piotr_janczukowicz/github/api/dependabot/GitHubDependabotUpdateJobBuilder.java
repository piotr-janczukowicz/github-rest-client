package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubDependabotUpdateJobBuilder {

    private long jobId;
    private long updateConfigId;
    private GitHubDependabotUpdateJobStatus status;
    private Instant finishedAt;
    private GitHubDependabotUpdateJobTrigger trigger;
    private String packageEcosystem;
    private List<String> directories;
    private String targetBranch;
    private String multiEcosystemGroup;
    private List<Integer> pullRequests;
    private List<GitHubDependabotUpdateJobError> errors;
    private String htmlUrl;

    private GitHubDependabotUpdateJobBuilder() {}

    public static GitHubDependabotUpdateJobBuilder builder() {
        return new GitHubDependabotUpdateJobBuilder();
    }

    public static GitHubDependabotUpdateJobBuilder builder(final GitHubDependabotUpdateJob from) {
        return new GitHubDependabotUpdateJobBuilder()
                .jobId(from.jobId())
                .updateConfigId(from.updateConfigId())
                .status(from.status())
                .finishedAt(from.finishedAt())
                .trigger(from.trigger())
                .packageEcosystem(from.packageEcosystem())
                .directories(from.directories())
                .targetBranch(from.targetBranch())
                .multiEcosystemGroup(from.multiEcosystemGroup())
                .pullRequests(from.pullRequests())
                .errors(from.errors())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubDependabotUpdateJobBuilder jobId(final long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder updateConfigId(final long updateConfigId) {
        this.updateConfigId = updateConfigId;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder status(final GitHubDependabotUpdateJobStatus status) {
        this.status = status;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder trigger(final GitHubDependabotUpdateJobTrigger trigger) {
        this.trigger = trigger;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder packageEcosystem(final String packageEcosystem) {
        this.packageEcosystem = packageEcosystem;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder directories(final List<String> directories) {
        this.directories = directories;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder multiEcosystemGroup(final String multiEcosystemGroup) {
        this.multiEcosystemGroup = multiEcosystemGroup;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder pullRequests(final List<Integer> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder errors(final List<GitHubDependabotUpdateJobError> errors) {
        this.errors = errors;
        return this;
    }

    public GitHubDependabotUpdateJobBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubDependabotUpdateJob build() {
        return new GitHubDependabotUpdateJob(jobId, updateConfigId, status, finishedAt, trigger, packageEcosystem, directories, targetBranch, multiEcosystemGroup, pullRequests, errors, htmlUrl);
    }
}
