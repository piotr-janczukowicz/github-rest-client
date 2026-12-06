package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder {

    private GitHubCodespacePullRequest pullRequest;
    private String location;
    private GitHubCodespaceGeo geo;
    private String machine;
    private String devcontainerPath;
    private String workingDirectory;
    private Integer idleTimeoutMinutes;

    private GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder() {}

    public static GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder builder() {
        return new GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder();
    }

    public static GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder builder(final GitHubCreateCodespaceForAuthenticatedUserPullRequestPayload from) {
        return new GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder()
                .pullRequest(from.pullRequest())
                .location(from.location())
                .geo(from.geo())
                .machine(from.machine())
                .devcontainerPath(from.devcontainerPath())
                .workingDirectory(from.workingDirectory())
                .idleTimeoutMinutes(from.idleTimeoutMinutes());
    }

    public GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder pullRequest(final GitHubCodespacePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder geo(final GitHubCodespaceGeo geo) {
        this.geo = geo;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder machine(final String machine) {
        this.machine = machine;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder devcontainerPath(final String devcontainerPath) {
        this.devcontainerPath = devcontainerPath;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder workingDirectory(final String workingDirectory) {
        this.workingDirectory = workingDirectory;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder idleTimeoutMinutes(final Integer idleTimeoutMinutes) {
        this.idleTimeoutMinutes = idleTimeoutMinutes;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserPullRequestPayload build() {
        return new GitHubCreateCodespaceForAuthenticatedUserPullRequestPayload(pullRequest, location, geo, machine, devcontainerPath, workingDirectory, idleTimeoutMinutes);
    }
}
