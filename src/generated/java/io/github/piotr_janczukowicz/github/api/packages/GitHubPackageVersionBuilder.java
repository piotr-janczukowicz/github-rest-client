package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPackageVersionBuilder {

    private long id;
    private String name;
    private String url;
    private String packageHtmlUrl;
    private String htmlUrl;
    private String license;
    private String description;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;
    private GitHubPackageVersionMetadata metadata;

    private GitHubPackageVersionBuilder() {}

    public static GitHubPackageVersionBuilder builder() {
        return new GitHubPackageVersionBuilder();
    }

    public static GitHubPackageVersionBuilder builder(final GitHubPackageVersion from) {
        return new GitHubPackageVersionBuilder()
                .id(from.id())
                .name(from.name())
                .url(from.url())
                .packageHtmlUrl(from.packageHtmlUrl())
                .htmlUrl(from.htmlUrl())
                .license(from.license())
                .description(from.description())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .deletedAt(from.deletedAt())
                .metadata(from.metadata());
    }

    public GitHubPackageVersionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPackageVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPackageVersionBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPackageVersionBuilder packageHtmlUrl(final String packageHtmlUrl) {
        this.packageHtmlUrl = packageHtmlUrl;
        return this;
    }

    public GitHubPackageVersionBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPackageVersionBuilder license(final String license) {
        this.license = license;
        return this;
    }

    public GitHubPackageVersionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubPackageVersionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPackageVersionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPackageVersionBuilder deletedAt(final Instant deletedAt) {
        this.deletedAt = deletedAt;
        return this;
    }

    public GitHubPackageVersionBuilder metadata(final GitHubPackageVersionMetadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubPackageVersion build() {
        return new GitHubPackageVersion(id, name, url, packageHtmlUrl, htmlUrl, license, description, createdAt, updatedAt, deletedAt, metadata);
    }
}
