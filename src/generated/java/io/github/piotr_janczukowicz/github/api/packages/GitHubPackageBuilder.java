package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubPackageBuilder {

    private long id;
    private String name;
    private GitHubPackageType packageType;
    private String url;
    private String htmlUrl;
    private int versionCount;
    private GitHubPackageVisibility visibility;
    private GitHubSimpleUser owner;
    private GitHubMinimalRepository repository;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubPackageBuilder() {}

    public static GitHubPackageBuilder builder() {
        return new GitHubPackageBuilder();
    }

    public static GitHubPackageBuilder builder(final GitHubPackage from) {
        return new GitHubPackageBuilder()
                .id(from.id())
                .name(from.name())
                .packageType(from.packageType())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .versionCount(from.versionCount())
                .visibility(from.visibility())
                .owner(from.owner())
                .repository(from.repository())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubPackageBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPackageBuilder packageType(final GitHubPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubPackageBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPackageBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPackageBuilder versionCount(final int versionCount) {
        this.versionCount = versionCount;
        return this;
    }

    public GitHubPackageBuilder visibility(final GitHubPackageVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubPackageBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubPackageBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubPackageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPackageBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPackage build() {
        return new GitHubPackage(id, name, packageType, url, htmlUrl, versionCount, visibility, owner, repository, createdAt, updatedAt);
    }
}
