package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubMigrationBuilder {

    private long id;
    private GitHubSimpleUser owner;
    private String guid;
    private String state;
    private boolean lockRepositories;
    private boolean excludeMetadata;
    private boolean excludeGitData;
    private boolean excludeAttachments;
    private boolean excludeReleases;
    private boolean excludeOwnerProjects;
    private boolean orgMetadataOnly;
    private String url;
    private Instant createdAt;
    private Instant updatedAt;
    private String nodeId;
    private String archiveUrl;
    private List<String> exclude;
    private List<GitHubSimpleRepository> repositories;

    private GitHubMigrationBuilder() {}

    public static GitHubMigrationBuilder builder() {
        return new GitHubMigrationBuilder();
    }

    public static GitHubMigrationBuilder builder(final GitHubMigration from) {
        return new GitHubMigrationBuilder()
                .id(from.id())
                .owner(from.owner())
                .guid(from.guid())
                .state(from.state())
                .lockRepositories(from.lockRepositories())
                .excludeMetadata(from.excludeMetadata())
                .excludeGitData(from.excludeGitData())
                .excludeAttachments(from.excludeAttachments())
                .excludeReleases(from.excludeReleases())
                .excludeOwnerProjects(from.excludeOwnerProjects())
                .orgMetadataOnly(from.orgMetadataOnly())
                .url(from.url())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .nodeId(from.nodeId())
                .archiveUrl(from.archiveUrl())
                .exclude(from.exclude())
                .repositories(from.repositories());
    }

    public GitHubMigrationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubMigrationBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubMigrationBuilder guid(final String guid) {
        this.guid = guid;
        return this;
    }

    public GitHubMigrationBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubMigrationBuilder lockRepositories(final boolean lockRepositories) {
        this.lockRepositories = lockRepositories;
        return this;
    }

    public GitHubMigrationBuilder excludeMetadata(final boolean excludeMetadata) {
        this.excludeMetadata = excludeMetadata;
        return this;
    }

    public GitHubMigrationBuilder excludeGitData(final boolean excludeGitData) {
        this.excludeGitData = excludeGitData;
        return this;
    }

    public GitHubMigrationBuilder excludeAttachments(final boolean excludeAttachments) {
        this.excludeAttachments = excludeAttachments;
        return this;
    }

    public GitHubMigrationBuilder excludeReleases(final boolean excludeReleases) {
        this.excludeReleases = excludeReleases;
        return this;
    }

    public GitHubMigrationBuilder excludeOwnerProjects(final boolean excludeOwnerProjects) {
        this.excludeOwnerProjects = excludeOwnerProjects;
        return this;
    }

    public GitHubMigrationBuilder orgMetadataOnly(final boolean orgMetadataOnly) {
        this.orgMetadataOnly = orgMetadataOnly;
        return this;
    }

    public GitHubMigrationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubMigrationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubMigrationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubMigrationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubMigrationBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubMigrationBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubMigrationBuilder repositories(final List<GitHubSimpleRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubMigration build() {
        return new GitHubMigration(id, owner, guid, state, lockRepositories, excludeMetadata, excludeGitData, excludeAttachments, excludeReleases, excludeOwnerProjects, orgMetadataOnly, url, createdAt, updatedAt, nodeId, archiveUrl, exclude, repositories);
    }
}
