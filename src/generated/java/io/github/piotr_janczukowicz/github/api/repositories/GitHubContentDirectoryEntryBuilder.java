package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContentDirectoryEntryBuilder {

    private GitHubContentDirectoryEntryType type;
    private long size;
    private String name;
    private String path;
    private String content;
    private String sha;
    private String url;
    private String gitUrl;
    private String htmlUrl;
    private String downloadUrl;
    private GitHubContentLinks links;

    private GitHubContentDirectoryEntryBuilder() {}

    public static GitHubContentDirectoryEntryBuilder builder() {
        return new GitHubContentDirectoryEntryBuilder();
    }

    public static GitHubContentDirectoryEntryBuilder builder(final GitHubContentDirectoryEntry from) {
        return new GitHubContentDirectoryEntryBuilder()
                .type(from.type())
                .size(from.size())
                .name(from.name())
                .path(from.path())
                .content(from.content())
                .sha(from.sha())
                .url(from.url())
                .gitUrl(from.gitUrl())
                .htmlUrl(from.htmlUrl())
                .downloadUrl(from.downloadUrl())
                .links(from.links());
    }

    public GitHubContentDirectoryEntryBuilder type(final GitHubContentDirectoryEntryType type) {
        this.type = type;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubContentDirectoryEntryBuilder links(final GitHubContentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubContentDirectoryEntry build() {
        return new GitHubContentDirectoryEntry(type, size, name, path, content, sha, url, gitUrl, htmlUrl, downloadUrl, links);
    }
}
