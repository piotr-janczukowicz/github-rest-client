package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodespaceBuilder {

    private long id;
    private String name;
    private String displayName;
    private String environmentId;
    private GitHubSimpleUser owner;
    private GitHubSimpleUser billableOwner;
    private GitHubMinimalRepository repository;
    private GitHubCodespaceMachine machine;
    private String devcontainerPath;
    private Boolean prebuild;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant lastUsedAt;
    private GitHubCodespaceState state;
    private String url;
    private GitHubCodespaceGitStatus gitStatus;
    private GitHubCodespaceLocation location;
    private Integer idleTimeoutMinutes;
    private String webUrl;
    private String machinesUrl;
    private String startUrl;
    private String stopUrl;
    private String publishUrl;
    private String pullsUrl;
    private List<String> recentFolders;
    private GitHubCodespaceRuntimeConstraints runtimeConstraints;
    private Boolean pendingOperation;
    private String pendingOperationDisabledReason;
    private String idleTimeoutNotice;
    private Integer retentionPeriodMinutes;
    private Instant retentionExpiresAt;
    private String lastKnownStopNotice;

    private GitHubCodespaceBuilder() {}

    public static GitHubCodespaceBuilder builder() {
        return new GitHubCodespaceBuilder();
    }

    public static GitHubCodespaceBuilder builder(final GitHubCodespace from) {
        return new GitHubCodespaceBuilder()
                .id(from.id())
                .name(from.name())
                .displayName(from.displayName())
                .environmentId(from.environmentId())
                .owner(from.owner())
                .billableOwner(from.billableOwner())
                .repository(from.repository())
                .machine(from.machine())
                .devcontainerPath(from.devcontainerPath())
                .prebuild(from.prebuild())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .lastUsedAt(from.lastUsedAt())
                .state(from.state())
                .url(from.url())
                .gitStatus(from.gitStatus())
                .location(from.location())
                .idleTimeoutMinutes(from.idleTimeoutMinutes())
                .webUrl(from.webUrl())
                .machinesUrl(from.machinesUrl())
                .startUrl(from.startUrl())
                .stopUrl(from.stopUrl())
                .publishUrl(from.publishUrl())
                .pullsUrl(from.pullsUrl())
                .recentFolders(from.recentFolders())
                .runtimeConstraints(from.runtimeConstraints())
                .pendingOperation(from.pendingOperation())
                .pendingOperationDisabledReason(from.pendingOperationDisabledReason())
                .idleTimeoutNotice(from.idleTimeoutNotice())
                .retentionPeriodMinutes(from.retentionPeriodMinutes())
                .retentionExpiresAt(from.retentionExpiresAt())
                .lastKnownStopNotice(from.lastKnownStopNotice());
    }

    public GitHubCodespaceBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCodespaceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodespaceBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubCodespaceBuilder environmentId(final String environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitHubCodespaceBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubCodespaceBuilder billableOwner(final GitHubSimpleUser billableOwner) {
        this.billableOwner = billableOwner;
        return this;
    }

    public GitHubCodespaceBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodespaceBuilder machine(final GitHubCodespaceMachine machine) {
        this.machine = machine;
        return this;
    }

    public GitHubCodespaceBuilder devcontainerPath(final String devcontainerPath) {
        this.devcontainerPath = devcontainerPath;
        return this;
    }

    public GitHubCodespaceBuilder prebuild(final Boolean prebuild) {
        this.prebuild = prebuild;
        return this;
    }

    public GitHubCodespaceBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodespaceBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodespaceBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitHubCodespaceBuilder state(final GitHubCodespaceState state) {
        this.state = state;
        return this;
    }

    public GitHubCodespaceBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodespaceBuilder gitStatus(final GitHubCodespaceGitStatus gitStatus) {
        this.gitStatus = gitStatus;
        return this;
    }

    public GitHubCodespaceBuilder location(final GitHubCodespaceLocation location) {
        this.location = location;
        return this;
    }

    public GitHubCodespaceBuilder idleTimeoutMinutes(final Integer idleTimeoutMinutes) {
        this.idleTimeoutMinutes = idleTimeoutMinutes;
        return this;
    }

    public GitHubCodespaceBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitHubCodespaceBuilder machinesUrl(final String machinesUrl) {
        this.machinesUrl = machinesUrl;
        return this;
    }

    public GitHubCodespaceBuilder startUrl(final String startUrl) {
        this.startUrl = startUrl;
        return this;
    }

    public GitHubCodespaceBuilder stopUrl(final String stopUrl) {
        this.stopUrl = stopUrl;
        return this;
    }

    public GitHubCodespaceBuilder publishUrl(final String publishUrl) {
        this.publishUrl = publishUrl;
        return this;
    }

    public GitHubCodespaceBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubCodespaceBuilder recentFolders(final List<String> recentFolders) {
        this.recentFolders = recentFolders;
        return this;
    }

    public GitHubCodespaceBuilder runtimeConstraints(final GitHubCodespaceRuntimeConstraints runtimeConstraints) {
        this.runtimeConstraints = runtimeConstraints;
        return this;
    }

    public GitHubCodespaceBuilder pendingOperation(final Boolean pendingOperation) {
        this.pendingOperation = pendingOperation;
        return this;
    }

    public GitHubCodespaceBuilder pendingOperationDisabledReason(final String pendingOperationDisabledReason) {
        this.pendingOperationDisabledReason = pendingOperationDisabledReason;
        return this;
    }

    public GitHubCodespaceBuilder idleTimeoutNotice(final String idleTimeoutNotice) {
        this.idleTimeoutNotice = idleTimeoutNotice;
        return this;
    }

    public GitHubCodespaceBuilder retentionPeriodMinutes(final Integer retentionPeriodMinutes) {
        this.retentionPeriodMinutes = retentionPeriodMinutes;
        return this;
    }

    public GitHubCodespaceBuilder retentionExpiresAt(final Instant retentionExpiresAt) {
        this.retentionExpiresAt = retentionExpiresAt;
        return this;
    }

    public GitHubCodespaceBuilder lastKnownStopNotice(final String lastKnownStopNotice) {
        this.lastKnownStopNotice = lastKnownStopNotice;
        return this;
    }

    public GitHubCodespace build() {
        return new GitHubCodespace(id, name, displayName, environmentId, owner, billableOwner, repository, machine, devcontainerPath, prebuild, createdAt, updatedAt, lastUsedAt, state, url, gitStatus, location, idleTimeoutMinutes, webUrl, machinesUrl, startUrl, stopUrl, publishUrl, pullsUrl, recentFolders, runtimeConstraints, pendingOperation, pendingOperationDisabledReason, idleTimeoutNotice, retentionPeriodMinutes, retentionExpiresAt, lastKnownStopNotice);
    }
}
