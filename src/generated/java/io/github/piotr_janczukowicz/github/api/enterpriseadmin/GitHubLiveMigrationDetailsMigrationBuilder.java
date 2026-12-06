package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubLiveMigrationDetailsMigrationBuilder {

    private String migrationId;
    private String status;
    private String sourceOrganizationLogin;
    private String targetOrganizationLogin;
    private String sourceRepositoryName;
    private Boolean sourceRepositoryArchived;
    private String targetRepositoryName;
    private String targetVisibility;
    private String targetApiEndpoint;
    private long targetMigrationId;
    private Instant createdAt;
    private Instant startedAt;
    private Instant completedAt;
    private Instant expiresAt;
    private List<GitHubLiveMigrationDetailsMigrationRepository> repositories;

    private GitHubLiveMigrationDetailsMigrationBuilder() {}

    public static GitHubLiveMigrationDetailsMigrationBuilder builder() {
        return new GitHubLiveMigrationDetailsMigrationBuilder();
    }

    public static GitHubLiveMigrationDetailsMigrationBuilder builder(final GitHubLiveMigrationDetailsMigration from) {
        return new GitHubLiveMigrationDetailsMigrationBuilder()
                .migrationId(from.migrationId())
                .status(from.status())
                .sourceOrganizationLogin(from.sourceOrganizationLogin())
                .targetOrganizationLogin(from.targetOrganizationLogin())
                .sourceRepositoryName(from.sourceRepositoryName())
                .sourceRepositoryArchived(from.sourceRepositoryArchived())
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

    public GitHubLiveMigrationDetailsMigrationBuilder migrationId(final String migrationId) {
        this.migrationId = migrationId;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder sourceOrganizationLogin(final String sourceOrganizationLogin) {
        this.sourceOrganizationLogin = sourceOrganizationLogin;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder targetOrganizationLogin(final String targetOrganizationLogin) {
        this.targetOrganizationLogin = targetOrganizationLogin;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder sourceRepositoryName(final String sourceRepositoryName) {
        this.sourceRepositoryName = sourceRepositoryName;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder sourceRepositoryArchived(final Boolean sourceRepositoryArchived) {
        this.sourceRepositoryArchived = sourceRepositoryArchived;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder targetRepositoryName(final String targetRepositoryName) {
        this.targetRepositoryName = targetRepositoryName;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder targetVisibility(final String targetVisibility) {
        this.targetVisibility = targetVisibility;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder targetApiEndpoint(final String targetApiEndpoint) {
        this.targetApiEndpoint = targetApiEndpoint;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder targetMigrationId(final long targetMigrationId) {
        this.targetMigrationId = targetMigrationId;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationBuilder repositories(final List<GitHubLiveMigrationDetailsMigrationRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubLiveMigrationDetailsMigration build() {
        return new GitHubLiveMigrationDetailsMigration(migrationId, status, sourceOrganizationLogin, targetOrganizationLogin, sourceRepositoryName, sourceRepositoryArchived, targetRepositoryName, targetVisibility, targetApiEndpoint, targetMigrationId, createdAt, startedAt, completedAt, expiresAt, repositories);
    }
}
