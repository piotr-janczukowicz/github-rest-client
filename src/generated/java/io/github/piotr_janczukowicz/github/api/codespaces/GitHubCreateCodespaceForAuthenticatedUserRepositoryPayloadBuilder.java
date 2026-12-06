package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder {

    private long repositoryId;
    private String ref;
    private String location;
    private GitHubCodespaceGeo geo;
    private String clientIp;
    private String machine;
    private String devcontainerPath;
    private Boolean multiRepoPermissionsOptOut;
    private String workingDirectory;
    private Integer idleTimeoutMinutes;
    private String displayName;
    private Integer retentionPeriodMinutes;

    private GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder() {}

    public static GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder builder() {
        return new GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder();
    }

    public static GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder builder(final GitHubCreateCodespaceForAuthenticatedUserRepositoryPayload from) {
        return new GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder()
                .repositoryId(from.repositoryId())
                .ref(from.ref())
                .location(from.location())
                .geo(from.geo())
                .clientIp(from.clientIp())
                .machine(from.machine())
                .devcontainerPath(from.devcontainerPath())
                .multiRepoPermissionsOptOut(from.multiRepoPermissionsOptOut())
                .workingDirectory(from.workingDirectory())
                .idleTimeoutMinutes(from.idleTimeoutMinutes())
                .displayName(from.displayName())
                .retentionPeriodMinutes(from.retentionPeriodMinutes());
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder geo(final GitHubCodespaceGeo geo) {
        this.geo = geo;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder clientIp(final String clientIp) {
        this.clientIp = clientIp;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder machine(final String machine) {
        this.machine = machine;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder devcontainerPath(final String devcontainerPath) {
        this.devcontainerPath = devcontainerPath;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder multiRepoPermissionsOptOut(final Boolean multiRepoPermissionsOptOut) {
        this.multiRepoPermissionsOptOut = multiRepoPermissionsOptOut;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder workingDirectory(final String workingDirectory) {
        this.workingDirectory = workingDirectory;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder idleTimeoutMinutes(final Integer idleTimeoutMinutes) {
        this.idleTimeoutMinutes = idleTimeoutMinutes;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder retentionPeriodMinutes(final Integer retentionPeriodMinutes) {
        this.retentionPeriodMinutes = retentionPeriodMinutes;
        return this;
    }

    public GitHubCreateCodespaceForAuthenticatedUserRepositoryPayload build() {
        return new GitHubCreateCodespaceForAuthenticatedUserRepositoryPayload(repositoryId, ref, location, geo, clientIp, machine, devcontainerPath, multiRepoPermissionsOptOut, workingDirectory, idleTimeoutMinutes, displayName, retentionPeriodMinutes);
    }
}
