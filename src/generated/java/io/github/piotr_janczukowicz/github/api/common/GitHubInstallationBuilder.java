package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubInstallationBuilder {

    private long id;
    private GitHubInstallationAccount account;
    private GitHubInstallationRepositorySelection repositorySelection;
    private String accessTokensUrl;
    private String repositoriesUrl;
    private String htmlUrl;
    private long appId;
    private String clientId;
    private long targetId;
    private String targetType;
    private GitHubAppPermissions permissions;
    private List<String> events;
    private Instant createdAt;
    private Instant updatedAt;
    private String singleFileName;
    private Boolean hasMultipleSingleFiles;
    private List<String> singleFilePaths;
    private String appSlug;
    private GitHubSimpleUser suspendedBy;
    private Instant suspendedAt;
    private String contactEmail;

    private GitHubInstallationBuilder() {}

    public static GitHubInstallationBuilder builder() {
        return new GitHubInstallationBuilder();
    }

    public static GitHubInstallationBuilder builder(final GitHubInstallation from) {
        return new GitHubInstallationBuilder()
                .id(from.id())
                .account(from.account())
                .repositorySelection(from.repositorySelection())
                .accessTokensUrl(from.accessTokensUrl())
                .repositoriesUrl(from.repositoriesUrl())
                .htmlUrl(from.htmlUrl())
                .appId(from.appId())
                .clientId(from.clientId())
                .targetId(from.targetId())
                .targetType(from.targetType())
                .permissions(from.permissions())
                .events(from.events())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .singleFileName(from.singleFileName())
                .hasMultipleSingleFiles(from.hasMultipleSingleFiles())
                .singleFilePaths(from.singleFilePaths())
                .appSlug(from.appSlug())
                .suspendedBy(from.suspendedBy())
                .suspendedAt(from.suspendedAt())
                .contactEmail(from.contactEmail());
    }

    public GitHubInstallationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubInstallationBuilder account(final GitHubInstallationAccount account) {
        this.account = account;
        return this;
    }

    public GitHubInstallationBuilder repositorySelection(final GitHubInstallationRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubInstallationBuilder accessTokensUrl(final String accessTokensUrl) {
        this.accessTokensUrl = accessTokensUrl;
        return this;
    }

    public GitHubInstallationBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubInstallationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubInstallationBuilder appId(final long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubInstallationBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubInstallationBuilder targetId(final long targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitHubInstallationBuilder targetType(final String targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitHubInstallationBuilder permissions(final GitHubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubInstallationBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubInstallationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubInstallationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubInstallationBuilder singleFileName(final String singleFileName) {
        this.singleFileName = singleFileName;
        return this;
    }

    public GitHubInstallationBuilder hasMultipleSingleFiles(final Boolean hasMultipleSingleFiles) {
        this.hasMultipleSingleFiles = hasMultipleSingleFiles;
        return this;
    }

    public GitHubInstallationBuilder singleFilePaths(final List<String> singleFilePaths) {
        this.singleFilePaths = singleFilePaths;
        return this;
    }

    public GitHubInstallationBuilder appSlug(final String appSlug) {
        this.appSlug = appSlug;
        return this;
    }

    public GitHubInstallationBuilder suspendedBy(final GitHubSimpleUser suspendedBy) {
        this.suspendedBy = suspendedBy;
        return this;
    }

    public GitHubInstallationBuilder suspendedAt(final Instant suspendedAt) {
        this.suspendedAt = suspendedAt;
        return this;
    }

    public GitHubInstallationBuilder contactEmail(final String contactEmail) {
        this.contactEmail = contactEmail;
        return this;
    }

    public GitHubInstallation build() {
        return new GitHubInstallation(id, account, repositorySelection, accessTokensUrl, repositoriesUrl, htmlUrl, appId, clientId, targetId, targetType, permissions, events, createdAt, updatedAt, singleFileName, hasMultipleSingleFiles, singleFilePaths, appSlug, suspendedBy, suspendedAt, contactEmail);
    }
}
