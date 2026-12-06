package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContentSymlinkBuilder {

    private GitHubContentSymlinkType type;
    private String target;
    private long size;
    private String name;
    private String path;
    private String sha;
    private String url;
    private String gitUrl;
    private String htmlUrl;
    private String downloadUrl;
    private GitHubContentLinks links;

    private GitHubContentSymlinkBuilder() {}

    public static GitHubContentSymlinkBuilder builder() {
        return new GitHubContentSymlinkBuilder();
    }

    public static GitHubContentSymlinkBuilder builder(final GitHubContentSymlink from) {
        return new GitHubContentSymlinkBuilder()
                .type(from.type())
                .target(from.target())
                .size(from.size())
                .name(from.name())
                .path(from.path())
                .sha(from.sha())
                .url(from.url())
                .gitUrl(from.gitUrl())
                .htmlUrl(from.htmlUrl())
                .downloadUrl(from.downloadUrl())
                .links(from.links());
    }

    public GitHubContentSymlinkBuilder type(final GitHubContentSymlinkType type) {
        this.type = type;
        return this;
    }

    public GitHubContentSymlinkBuilder target(final String target) {
        this.target = target;
        return this;
    }

    public GitHubContentSymlinkBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubContentSymlinkBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubContentSymlinkBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubContentSymlinkBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubContentSymlinkBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubContentSymlinkBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubContentSymlinkBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubContentSymlinkBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubContentSymlinkBuilder links(final GitHubContentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubContentSymlink build() {
        return new GitHubContentSymlink(type, target, size, name, path, sha, url, gitUrl, htmlUrl, downloadUrl, links);
    }
}
