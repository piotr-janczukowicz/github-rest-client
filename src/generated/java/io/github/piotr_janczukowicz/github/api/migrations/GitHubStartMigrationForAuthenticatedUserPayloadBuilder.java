package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubStartMigrationForAuthenticatedUserPayloadBuilder {

    private Boolean lockRepositories;
    private Boolean excludeMetadata;
    private Boolean excludeGitData;
    private Boolean excludeAttachments;
    private Boolean excludeReleases;
    private Boolean excludeOwnerProjects;
    private Boolean orgMetadataOnly;
    private List<GitHubMigrationExclude> exclude;
    private List<String> repositories;

    private GitHubStartMigrationForAuthenticatedUserPayloadBuilder() {}

    public static GitHubStartMigrationForAuthenticatedUserPayloadBuilder builder() {
        return new GitHubStartMigrationForAuthenticatedUserPayloadBuilder();
    }

    public static GitHubStartMigrationForAuthenticatedUserPayloadBuilder builder(final GitHubStartMigrationForAuthenticatedUserPayload from) {
        return new GitHubStartMigrationForAuthenticatedUserPayloadBuilder()
                .lockRepositories(from.lockRepositories())
                .excludeMetadata(from.excludeMetadata())
                .excludeGitData(from.excludeGitData())
                .excludeAttachments(from.excludeAttachments())
                .excludeReleases(from.excludeReleases())
                .excludeOwnerProjects(from.excludeOwnerProjects())
                .orgMetadataOnly(from.orgMetadataOnly())
                .exclude(from.exclude())
                .repositories(from.repositories());
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder lockRepositories(final Boolean lockRepositories) {
        this.lockRepositories = lockRepositories;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder excludeMetadata(final Boolean excludeMetadata) {
        this.excludeMetadata = excludeMetadata;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder excludeGitData(final Boolean excludeGitData) {
        this.excludeGitData = excludeGitData;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder excludeAttachments(final Boolean excludeAttachments) {
        this.excludeAttachments = excludeAttachments;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder excludeReleases(final Boolean excludeReleases) {
        this.excludeReleases = excludeReleases;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder excludeOwnerProjects(final Boolean excludeOwnerProjects) {
        this.excludeOwnerProjects = excludeOwnerProjects;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder orgMetadataOnly(final Boolean orgMetadataOnly) {
        this.orgMetadataOnly = orgMetadataOnly;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder exclude(final List<GitHubMigrationExclude> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubStartMigrationForAuthenticatedUserPayload build() {
        return new GitHubStartMigrationForAuthenticatedUserPayload(lockRepositories, excludeMetadata, excludeGitData, excludeAttachments, excludeReleases, excludeOwnerProjects, orgMetadataOnly, exclude, repositories);
    }
}
