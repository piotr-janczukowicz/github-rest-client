package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateArtifactStorageRecordPayloadBuilder {

    private String name;
    private String digest;
    private String version;
    private String artifactUrl;
    private String path;
    private String registryUrl;
    private String repository;
    private GitHubArtifactStorageStatus status;
    private String githubRepository;
    private Boolean returnRecords;

    private GitHubCreateArtifactStorageRecordPayloadBuilder() {}

    public static GitHubCreateArtifactStorageRecordPayloadBuilder builder() {
        return new GitHubCreateArtifactStorageRecordPayloadBuilder();
    }

    public static GitHubCreateArtifactStorageRecordPayloadBuilder builder(final GitHubCreateArtifactStorageRecordPayload from) {
        return new GitHubCreateArtifactStorageRecordPayloadBuilder()
                .name(from.name())
                .digest(from.digest())
                .version(from.version())
                .artifactUrl(from.artifactUrl())
                .path(from.path())
                .registryUrl(from.registryUrl())
                .repository(from.repository())
                .status(from.status())
                .githubRepository(from.githubRepository())
                .returnRecords(from.returnRecords());
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder artifactUrl(final String artifactUrl) {
        this.artifactUrl = artifactUrl;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder registryUrl(final String registryUrl) {
        this.registryUrl = registryUrl;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder status(final GitHubArtifactStorageStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder githubRepository(final String githubRepository) {
        this.githubRepository = githubRepository;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayloadBuilder returnRecords(final Boolean returnRecords) {
        this.returnRecords = returnRecords;
        return this;
    }

    public GitHubCreateArtifactStorageRecordPayload build() {
        return new GitHubCreateArtifactStorageRecordPayload(name, digest, version, artifactUrl, path, registryUrl, repository, status, githubRepository, returnRecords);
    }
}
