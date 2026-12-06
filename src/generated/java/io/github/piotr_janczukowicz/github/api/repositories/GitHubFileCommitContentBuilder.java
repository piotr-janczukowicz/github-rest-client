package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFileCommitContentBuilder {

    private String name;
    private String path;
    private String sha;
    private Long size;
    private String url;
    private String htmlUrl;
    private String gitUrl;
    private String downloadUrl;
    private String type;
    private GitHubFileCommitContentLinks links;

    private GitHubFileCommitContentBuilder() {}

    public static GitHubFileCommitContentBuilder builder() {
        return new GitHubFileCommitContentBuilder();
    }

    public static GitHubFileCommitContentBuilder builder(final GitHubFileCommitContent from) {
        return new GitHubFileCommitContentBuilder()
                .name(from.name())
                .path(from.path())
                .sha(from.sha())
                .size(from.size())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .gitUrl(from.gitUrl())
                .downloadUrl(from.downloadUrl())
                .type(from.type())
                .links(from.links());
    }

    public GitHubFileCommitContentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubFileCommitContentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubFileCommitContentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubFileCommitContentBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubFileCommitContentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubFileCommitContentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubFileCommitContentBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubFileCommitContentBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubFileCommitContentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubFileCommitContentBuilder links(final GitHubFileCommitContentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubFileCommitContent build() {
        return new GitHubFileCommitContent(name, path, sha, size, url, htmlUrl, gitUrl, downloadUrl, type, links);
    }
}
