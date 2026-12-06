package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationDetailsMigrationRepositoryBuilder {

    private String sourceRepositoryUrl;
    private String targetRepositoryUrl;
    private String status;

    private GitHubLiveMigrationDetailsMigrationRepositoryBuilder() {}

    public static GitHubLiveMigrationDetailsMigrationRepositoryBuilder builder() {
        return new GitHubLiveMigrationDetailsMigrationRepositoryBuilder();
    }

    public static GitHubLiveMigrationDetailsMigrationRepositoryBuilder builder(final GitHubLiveMigrationDetailsMigrationRepository from) {
        return new GitHubLiveMigrationDetailsMigrationRepositoryBuilder()
                .sourceRepositoryUrl(from.sourceRepositoryUrl())
                .targetRepositoryUrl(from.targetRepositoryUrl())
                .status(from.status());
    }

    public GitHubLiveMigrationDetailsMigrationRepositoryBuilder sourceRepositoryUrl(final String sourceRepositoryUrl) {
        this.sourceRepositoryUrl = sourceRepositoryUrl;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationRepositoryBuilder targetRepositoryUrl(final String targetRepositoryUrl) {
        this.targetRepositoryUrl = targetRepositoryUrl;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationRepositoryBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubLiveMigrationDetailsMigrationRepository build() {
        return new GitHubLiveMigrationDetailsMigrationRepository(sourceRepositoryUrl, targetRepositoryUrl, status);
    }
}
