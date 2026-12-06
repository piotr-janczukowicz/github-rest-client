package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPreReceiveHookEnvironmentBuilder {

    private Long id;
    private String name;
    private String imageUrl;
    private String url;
    private String htmlUrl;
    private Boolean defaultEnvironment;
    private Instant createdAt;
    private Integer hooksCount;
    private GitHubPreReceiveHookEnvironmentDownload download;

    private GitHubPreReceiveHookEnvironmentBuilder() {}

    public static GitHubPreReceiveHookEnvironmentBuilder builder() {
        return new GitHubPreReceiveHookEnvironmentBuilder();
    }

    public static GitHubPreReceiveHookEnvironmentBuilder builder(final GitHubPreReceiveHookEnvironment from) {
        return new GitHubPreReceiveHookEnvironmentBuilder()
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

    public GitHubPreReceiveHookEnvironmentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentBuilder defaultEnvironment(final Boolean defaultEnvironment) {
        this.defaultEnvironment = defaultEnvironment;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentBuilder hooksCount(final Integer hooksCount) {
        this.hooksCount = hooksCount;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentBuilder download(final GitHubPreReceiveHookEnvironmentDownload download) {
        this.download = download;
        return this;
    }

    public GitHubPreReceiveHookEnvironment build() {
        return new GitHubPreReceiveHookEnvironment(id, name, imageUrl, url, htmlUrl, defaultEnvironment, createdAt, hooksCount, download);
    }
}
