package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubArtifactListedStorageRecordsStorageRecordBuilder {

    private Long id;
    private String name;
    private String digest;
    private String artifactUrl;
    private String registryUrl;
    private String repository;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubArtifactListedStorageRecordsStorageRecordBuilder() {}

    public static GitHubArtifactListedStorageRecordsStorageRecordBuilder builder() {
        return new GitHubArtifactListedStorageRecordsStorageRecordBuilder();
    }

    public static GitHubArtifactListedStorageRecordsStorageRecordBuilder builder(final GitHubArtifactListedStorageRecordsStorageRecord from) {
        return new GitHubArtifactListedStorageRecordsStorageRecordBuilder()
                .id(from.id())
                .name(from.name())
                .digest(from.digest())
                .artifactUrl(from.artifactUrl())
                .registryUrl(from.registryUrl())
                .repository(from.repository())
                .status(from.status())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder artifactUrl(final String artifactUrl) {
        this.artifactUrl = artifactUrl;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder registryUrl(final String registryUrl) {
        this.registryUrl = registryUrl;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecordBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubArtifactListedStorageRecordsStorageRecord build() {
        return new GitHubArtifactListedStorageRecordsStorageRecord(id, name, digest, artifactUrl, registryUrl, repository, status, createdAt, updatedAt);
    }
}
