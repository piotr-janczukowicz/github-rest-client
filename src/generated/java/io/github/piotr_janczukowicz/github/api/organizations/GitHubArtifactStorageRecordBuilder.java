package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubArtifactStorageRecordBuilder {

    private Long id;
    private String name;
    private String digest;
    private String artifactUrl;
    private String registryUrl;
    private String repository;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubArtifactStorageRecordBuilder() {}

    public static GitHubArtifactStorageRecordBuilder builder() {
        return new GitHubArtifactStorageRecordBuilder();
    }

    public static GitHubArtifactStorageRecordBuilder builder(final GitHubArtifactStorageRecord from) {
        return new GitHubArtifactStorageRecordBuilder()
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

    public GitHubArtifactStorageRecordBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubArtifactStorageRecordBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubArtifactStorageRecordBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubArtifactStorageRecordBuilder artifactUrl(final String artifactUrl) {
        this.artifactUrl = artifactUrl;
        return this;
    }

    public GitHubArtifactStorageRecordBuilder registryUrl(final String registryUrl) {
        this.registryUrl = registryUrl;
        return this;
    }

    public GitHubArtifactStorageRecordBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubArtifactStorageRecordBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubArtifactStorageRecordBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubArtifactStorageRecordBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubArtifactStorageRecord build() {
        return new GitHubArtifactStorageRecord(id, name, digest, artifactUrl, registryUrl, repository, status, createdAt, updatedAt);
    }
}
