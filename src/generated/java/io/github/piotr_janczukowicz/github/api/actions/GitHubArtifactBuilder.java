package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubArtifactBuilder {

    private long id;
    private String nodeId;
    private String name;
    private long sizeInBytes;
    private String url;
    private String archiveDownloadUrl;
    private boolean expired;
    private Instant createdAt;
    private Instant expiresAt;
    private Instant updatedAt;
    private String digest;
    private GitHubArtifactWorkflowRun workflowRun;

    private GitHubArtifactBuilder() {}

    public static GitHubArtifactBuilder builder() {
        return new GitHubArtifactBuilder();
    }

    public static GitHubArtifactBuilder builder(final GitHubArtifact from) {
        return new GitHubArtifactBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .sizeInBytes(from.sizeInBytes())
                .url(from.url())
                .archiveDownloadUrl(from.archiveDownloadUrl())
                .expired(from.expired())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .updatedAt(from.updatedAt())
                .digest(from.digest())
                .workflowRun(from.workflowRun());
    }

    public GitHubArtifactBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubArtifactBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubArtifactBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubArtifactBuilder sizeInBytes(final long sizeInBytes) {
        this.sizeInBytes = sizeInBytes;
        return this;
    }

    public GitHubArtifactBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubArtifactBuilder archiveDownloadUrl(final String archiveDownloadUrl) {
        this.archiveDownloadUrl = archiveDownloadUrl;
        return this;
    }

    public GitHubArtifactBuilder expired(final boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitHubArtifactBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubArtifactBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubArtifactBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubArtifactBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubArtifactBuilder workflowRun(final GitHubArtifactWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubArtifact build() {
        return new GitHubArtifact(id, nodeId, name, sizeInBytes, url, archiveDownloadUrl, expired, createdAt, expiresAt, updatedAt, digest, workflowRun);
    }
}
