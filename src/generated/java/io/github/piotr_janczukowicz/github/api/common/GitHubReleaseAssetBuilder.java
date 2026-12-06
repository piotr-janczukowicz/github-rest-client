package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubReleaseAssetBuilder {

    private String url;
    private String browserDownloadUrl;
    private long id;
    private String nodeId;
    private String name;
    private String label;
    private GitHubReleaseAssetState state;
    private String contentType;
    private long size;
    private String digest;
    private int downloadCount;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubSimpleUser uploader;

    private GitHubReleaseAssetBuilder() {}

    public static GitHubReleaseAssetBuilder builder() {
        return new GitHubReleaseAssetBuilder();
    }

    public static GitHubReleaseAssetBuilder builder(final GitHubReleaseAsset from) {
        return new GitHubReleaseAssetBuilder()
                .url(from.url())
                .browserDownloadUrl(from.browserDownloadUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .label(from.label())
                .state(from.state())
                .contentType(from.contentType())
                .size(from.size())
                .digest(from.digest())
                .downloadCount(from.downloadCount())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .uploader(from.uploader());
    }

    public GitHubReleaseAssetBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubReleaseAssetBuilder browserDownloadUrl(final String browserDownloadUrl) {
        this.browserDownloadUrl = browserDownloadUrl;
        return this;
    }

    public GitHubReleaseAssetBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubReleaseAssetBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubReleaseAssetBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubReleaseAssetBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubReleaseAssetBuilder state(final GitHubReleaseAssetState state) {
        this.state = state;
        return this;
    }

    public GitHubReleaseAssetBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubReleaseAssetBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubReleaseAssetBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubReleaseAssetBuilder downloadCount(final int downloadCount) {
        this.downloadCount = downloadCount;
        return this;
    }

    public GitHubReleaseAssetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubReleaseAssetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubReleaseAssetBuilder uploader(final GitHubSimpleUser uploader) {
        this.uploader = uploader;
        return this;
    }

    public GitHubReleaseAsset build() {
        return new GitHubReleaseAsset(url, browserDownloadUrl, id, nodeId, name, label, state, contentType, size, digest, downloadCount, createdAt, updatedAt, uploader);
    }
}
