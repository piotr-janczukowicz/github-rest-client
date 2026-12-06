package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationListMigrationRepositoryBuilder {

    private String sourceRepositoryUrl;
    private String targetRepositoryUrl;
    private String status;

    private GitHubLiveMigrationListMigrationRepositoryBuilder() {}

    public static GitHubLiveMigrationListMigrationRepositoryBuilder builder() {
        return new GitHubLiveMigrationListMigrationRepositoryBuilder();
    }

    public static GitHubLiveMigrationListMigrationRepositoryBuilder builder(final GitHubLiveMigrationListMigrationRepository from) {
        return new GitHubLiveMigrationListMigrationRepositoryBuilder()
                .sourceRepositoryUrl(from.sourceRepositoryUrl())
                .targetRepositoryUrl(from.targetRepositoryUrl())
                .status(from.status());
    }

    public GitHubLiveMigrationListMigrationRepositoryBuilder sourceRepositoryUrl(final String sourceRepositoryUrl) {
        this.sourceRepositoryUrl = sourceRepositoryUrl;
        return this;
    }

    public GitHubLiveMigrationListMigrationRepositoryBuilder targetRepositoryUrl(final String targetRepositoryUrl) {
        this.targetRepositoryUrl = targetRepositoryUrl;
        return this;
    }

    public GitHubLiveMigrationListMigrationRepositoryBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubLiveMigrationListMigrationRepository build() {
        return new GitHubLiveMigrationListMigrationRepository(sourceRepositoryUrl, targetRepositoryUrl, status);
    }
}
