package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder {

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

    private GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder() {}

    public static GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder builder() {
        return new GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder();
    }

    public static GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder builder(final GitHubCreateCodespaceWithRepoForAuthenticatedUserPayload from) {
        return new GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder()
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

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder geo(final GitHubCodespaceGeo geo) {
        this.geo = geo;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder clientIp(final String clientIp) {
        this.clientIp = clientIp;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder machine(final String machine) {
        this.machine = machine;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder devcontainerPath(final String devcontainerPath) {
        this.devcontainerPath = devcontainerPath;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder multiRepoPermissionsOptOut(final Boolean multiRepoPermissionsOptOut) {
        this.multiRepoPermissionsOptOut = multiRepoPermissionsOptOut;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder workingDirectory(final String workingDirectory) {
        this.workingDirectory = workingDirectory;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder idleTimeoutMinutes(final Integer idleTimeoutMinutes) {
        this.idleTimeoutMinutes = idleTimeoutMinutes;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder retentionPeriodMinutes(final Integer retentionPeriodMinutes) {
        this.retentionPeriodMinutes = retentionPeriodMinutes;
        return this;
    }

    public GitHubCreateCodespaceWithRepoForAuthenticatedUserPayload build() {
        return new GitHubCreateCodespaceWithRepoForAuthenticatedUserPayload(ref, location, geo, clientIp, machine, devcontainerPath, multiRepoPermissionsOptOut, workingDirectory, idleTimeoutMinutes, displayName, retentionPeriodMinutes);
    }
}
