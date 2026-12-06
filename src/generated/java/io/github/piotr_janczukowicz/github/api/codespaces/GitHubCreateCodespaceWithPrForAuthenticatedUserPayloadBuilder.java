package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder {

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

    private GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder() {}

    public static GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder builder() {
        return new GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder();
    }

    public static GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder builder(final GitHubCreateCodespaceWithPrForAuthenticatedUserPayload from) {
        return new GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder()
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

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder geo(final GitHubCodespaceGeo geo) {
        this.geo = geo;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder clientIp(final String clientIp) {
        this.clientIp = clientIp;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder machine(final String machine) {
        this.machine = machine;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder devcontainerPath(final String devcontainerPath) {
        this.devcontainerPath = devcontainerPath;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder multiRepoPermissionsOptOut(final Boolean multiRepoPermissionsOptOut) {
        this.multiRepoPermissionsOptOut = multiRepoPermissionsOptOut;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder workingDirectory(final String workingDirectory) {
        this.workingDirectory = workingDirectory;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder idleTimeoutMinutes(final Integer idleTimeoutMinutes) {
        this.idleTimeoutMinutes = idleTimeoutMinutes;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder retentionPeriodMinutes(final Integer retentionPeriodMinutes) {
        this.retentionPeriodMinutes = retentionPeriodMinutes;
        return this;
    }

    public GitHubCreateCodespaceWithPrForAuthenticatedUserPayload build() {
        return new GitHubCreateCodespaceWithPrForAuthenticatedUserPayload(location, geo, clientIp, machine, devcontainerPath, multiRepoPermissionsOptOut, workingDirectory, idleTimeoutMinutes, displayName, retentionPeriodMinutes);
    }
}
