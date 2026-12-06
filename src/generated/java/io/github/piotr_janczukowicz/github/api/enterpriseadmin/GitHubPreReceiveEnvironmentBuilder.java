package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPreReceiveEnvironmentBuilder {

    private Long id;
    private String name;
    private String imageUrl;
    private String url;
    private String htmlUrl;
    private Boolean defaultEnvironment;
    private Instant createdAt;
    private Integer hooksCount;
    private GitHubPreReceiveEnvironmentDownload download;

    private GitHubPreReceiveEnvironmentBuilder() {}

    public static GitHubPreReceiveEnvironmentBuilder builder() {
        return new GitHubPreReceiveEnvironmentBuilder();
    }

    public static GitHubPreReceiveEnvironmentBuilder builder(final GitHubPreReceiveEnvironment from) {
        return new GitHubPreReceiveEnvironmentBuilder()
                .id(from.id())
                .name(from.name())
                .imageUrl(from.imageUrl())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .defaultEnvironment(from.defaultEnvironment())
                .createdAt(from.createdAt())
                .hooksCount(from.hooksCount())
                .download(from.download());
    }

    public GitHubPreReceiveEnvironmentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPreReceiveEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPreReceiveEnvironmentBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitHubPreReceiveEnvironmentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPreReceiveEnvironmentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPreReceiveEnvironmentBuilder defaultEnvironment(final Boolean defaultEnvironment) {
        this.defaultEnvironment = defaultEnvironment;
        return this;
    }

    public GitHubPreReceiveEnvironmentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPreReceiveEnvironmentBuilder hooksCount(final Integer hooksCount) {
        this.hooksCount = hooksCount;
        return this;
    }

    public GitHubPreReceiveEnvironmentBuilder download(final GitHubPreReceiveEnvironmentDownload download) {
        this.download = download;
        return this;
    }

    public GitHubPreReceiveEnvironment build() {
        return new GitHubPreReceiveEnvironment(id, name, imageUrl, url, htmlUrl, defaultEnvironment, createdAt, hooksCount, download);
    }
}
