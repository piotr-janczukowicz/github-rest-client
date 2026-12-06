package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodespaceWithFullRepositoryBuilder {

    private long id;
    private String name;
    private String displayName;
    private String environmentId;
    private GitHubSimpleUser owner;
    private GitHubSimpleUser billableOwner;
    private GitHubFullRepository repository;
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

    private GitHubCodespaceWithFullRepositoryBuilder() {}

    public static GitHubCodespaceWithFullRepositoryBuilder builder() {
        return new GitHubCodespaceWithFullRepositoryBuilder();
    }

    public static GitHubCodespaceWithFullRepositoryBuilder builder(final GitHubCodespaceWithFullRepository from) {
        return new GitHubCodespaceWithFullRepositoryBuilder()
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
                .retentionExpiresAt(from.retentionExpiresAt());
    }

    public GitHubCodespaceWithFullRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder environmentId(final String environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder billableOwner(final GitHubSimpleUser billableOwner) {
        this.billableOwner = billableOwner;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder repository(final GitHubFullRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder machine(final GitHubCodespaceMachine machine) {
        this.machine = machine;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder devcontainerPath(final String devcontainerPath) {
        this.devcontainerPath = devcontainerPath;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder prebuild(final Boolean prebuild) {
        this.prebuild = prebuild;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder state(final GitHubCodespaceState state) {
        this.state = state;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder gitStatus(final GitHubCodespaceGitStatus gitStatus) {
        this.gitStatus = gitStatus;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder location(final GitHubCodespaceLocation location) {
        this.location = location;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder idleTimeoutMinutes(final Integer idleTimeoutMinutes) {
        this.idleTimeoutMinutes = idleTimeoutMinutes;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder machinesUrl(final String machinesUrl) {
        this.machinesUrl = machinesUrl;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder startUrl(final String startUrl) {
        this.startUrl = startUrl;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder stopUrl(final String stopUrl) {
        this.stopUrl = stopUrl;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder publishUrl(final String publishUrl) {
        this.publishUrl = publishUrl;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder recentFolders(final List<String> recentFolders) {
        this.recentFolders = recentFolders;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder runtimeConstraints(final GitHubCodespaceRuntimeConstraints runtimeConstraints) {
        this.runtimeConstraints = runtimeConstraints;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder pendingOperation(final Boolean pendingOperation) {
        this.pendingOperation = pendingOperation;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder pendingOperationDisabledReason(final String pendingOperationDisabledReason) {
        this.pendingOperationDisabledReason = pendingOperationDisabledReason;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder idleTimeoutNotice(final String idleTimeoutNotice) {
        this.idleTimeoutNotice = idleTimeoutNotice;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder retentionPeriodMinutes(final Integer retentionPeriodMinutes) {
        this.retentionPeriodMinutes = retentionPeriodMinutes;
        return this;
    }

    public GitHubCodespaceWithFullRepositoryBuilder retentionExpiresAt(final Instant retentionExpiresAt) {
        this.retentionExpiresAt = retentionExpiresAt;
        return this;
    }

    public GitHubCodespaceWithFullRepository build() {
        return new GitHubCodespaceWithFullRepository(id, name, displayName, environmentId, owner, billableOwner, repository, machine, devcontainerPath, prebuild, createdAt, updatedAt, lastUsedAt, state, url, gitStatus, location, idleTimeoutMinutes, webUrl, machinesUrl, startUrl, stopUrl, publishUrl, pullsUrl, recentFolders, runtimeConstraints, pendingOperation, pendingOperationDisabledReason, idleTimeoutNotice, retentionPeriodMinutes, retentionExpiresAt);
    }
}
