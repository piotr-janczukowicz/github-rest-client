package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubLiveMigrationListMigrationBuilder {

    private String migrationId;
    private String status;
    private String sourceOrganizationLogin;
    private String targetOrganizationLogin;
    private String sourceRepositoryName;
    private String targetRepositoryName;
    private String targetVisibility;
    private String targetApiEndpoint;
    private long targetMigrationId;
    private Instant createdAt;
    private Instant startedAt;
    private Instant completedAt;
    private Instant expiresAt;
    private List<GitHubLiveMigrationListMigrationRepository> repositories;

    private GitHubLiveMigrationListMigrationBuilder() {}

    public static GitHubLiveMigrationListMigrationBuilder builder() {
        return new GitHubLiveMigrationListMigrationBuilder();
    }

    public static GitHubLiveMigrationListMigrationBuilder builder(final GitHubLiveMigrationListMigration from) {
        return new GitHubLiveMigrationListMigrationBuilder()
                .migrationId(from.migrationId())
                .status(from.status())
                .sourceOrganizationLogin(from.sourceOrganizationLogin())
                .targetOrganizationLogin(from.targetOrganizationLogin())
                .sourceRepositoryName(from.sourceRepositoryName())
                .targetRepositoryName(from.targetRepositoryName())
                .targetVisibility(from.targetVisibility())
                .targetApiEndpoint(from.targetApiEndpoint())
                .targetMigrationId(from.targetMigrationId())
                .createdAt(from.createdAt())
                .startedAt(from.startedAt())
                .completedAt(from.completedAt())
                .expiresAt(from.expiresAt())
                .repositories(from.repositories());
    }

    public GitHubLiveMigrationListMigrationBuilder migrationId(final String migrationId) {
        this.migrationId = migrationId;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder sourceOrganizationLogin(final String sourceOrganizationLogin) {
        this.sourceOrganizationLogin = sourceOrganizationLogin;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder targetOrganizationLogin(final String targetOrganizationLogin) {
        this.targetOrganizationLogin = targetOrganizationLogin;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder sourceRepositoryName(final String sourceRepositoryName) {
        this.sourceRepositoryName = sourceRepositoryName;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder targetRepositoryName(final String targetRepositoryName) {
        this.targetRepositoryName = targetRepositoryName;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder targetVisibility(final String targetVisibility) {
        this.targetVisibility = targetVisibility;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder targetApiEndpoint(final String targetApiEndpoint) {
        this.targetApiEndpoint = targetApiEndpoint;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder targetMigrationId(final long targetMigrationId) {
        this.targetMigrationId = targetMigrationId;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubLiveMigrationListMigrationBuilder repositories(final List<GitHubLiveMigrationListMigrationRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubLiveMigrationListMigration build() {
        return new GitHubLiveMigrationListMigration(migrationId, status, sourceOrganizationLogin, targetOrganizationLogin, sourceRepositoryName, targetRepositoryName, targetVisibility, targetApiEndpoint, targetMigrationId, createdAt, startedAt, completedAt, expiresAt, repositories);
    }
}
