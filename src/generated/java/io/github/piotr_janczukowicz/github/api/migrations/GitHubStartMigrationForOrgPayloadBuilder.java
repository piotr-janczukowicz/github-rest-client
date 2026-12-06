package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubStartMigrationForOrgPayloadBuilder {

    private List<String> repositories;
    private Boolean lockRepositories;
    private Boolean excludeMetadata;
    private Boolean excludeGitData;
    private Boolean excludeAttachments;
    private Boolean excludeReleases;
    private Boolean excludeOwnerProjects;
    private Boolean orgMetadataOnly;
    private List<GitHubMigrationExclude> exclude;

    private GitHubStartMigrationForOrgPayloadBuilder() {}

    public static GitHubStartMigrationForOrgPayloadBuilder builder() {
        return new GitHubStartMigrationForOrgPayloadBuilder();
    }

    public static GitHubStartMigrationForOrgPayloadBuilder builder(final GitHubStartMigrationForOrgPayload from) {
        return new GitHubStartMigrationForOrgPayloadBuilder()
                .repositories(from.repositories())
                .lockRepositories(from.lockRepositories())
                .excludeMetadata(from.excludeMetadata())
                .excludeGitData(from.excludeGitData())
                .excludeAttachments(from.excludeAttachments())
                .excludeReleases(from.excludeReleases())
                .excludeOwnerProjects(from.excludeOwnerProjects())
                .orgMetadataOnly(from.orgMetadataOnly())
                .exclude(from.exclude());
    }

    public GitHubStartMigrationForOrgPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubStartMigrationForOrgPayloadBuilder lockRepositories(final Boolean lockRepositories) {
        this.lockRepositories = lockRepositories;
        return this;
    }

    public GitHubStartMigrationForOrgPayloadBuilder excludeMetadata(final Boolean excludeMetadata) {
        this.excludeMetadata = excludeMetadata;
        return this;
    }

    public GitHubStartMigrationForOrgPayloadBuilder excludeGitData(final Boolean excludeGitData) {
        this.excludeGitData = excludeGitData;
        return this;
    }

    public GitHubStartMigrationForOrgPayloadBuilder excludeAttachments(final Boolean excludeAttachments) {
        this.excludeAttachments = excludeAttachments;
        return this;
    }

    public GitHubStartMigrationForOrgPayloadBuilder excludeReleases(final Boolean excludeReleases) {
        this.excludeReleases = excludeReleases;
        return this;
    }

    public GitHubStartMigrationForOrgPayloadBuilder excludeOwnerProjects(final Boolean excludeOwnerProjects) {
        this.excludeOwnerProjects = excludeOwnerProjects;
        return this;
    }

    public GitHubStartMigrationForOrgPayloadBuilder orgMetadataOnly(final Boolean orgMetadataOnly) {
        this.orgMetadataOnly = orgMetadataOnly;
        return this;
    }

    public GitHubStartMigrationForOrgPayloadBuilder exclude(final List<GitHubMigrationExclude> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubStartMigrationForOrgPayload build() {
        return new GitHubStartMigrationForOrgPayload(repositories, lockRepositories, excludeMetadata, excludeGitData, excludeAttachments, excludeReleases, excludeOwnerProjects, orgMetadataOnly, exclude);
    }
}
