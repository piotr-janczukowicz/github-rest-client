package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContentFileBuilder {

    private GitHubContentFileType type;
    private String encoding;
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
    private String target;
    private String submoduleGitUrl;

    private GitHubContentFileBuilder() {}

    public static GitHubContentFileBuilder builder() {
        return new GitHubContentFileBuilder();
    }

    public static GitHubContentFileBuilder builder(final GitHubContentFile from) {
        return new GitHubContentFileBuilder()
                .type(from.type())
                .encoding(from.encoding())
                .size(from.size())
                .name(from.name())
                .path(from.path())
                .content(from.content())
                .sha(from.sha())
                .url(from.url())
                .gitUrl(from.gitUrl())
                .htmlUrl(from.htmlUrl())
                .downloadUrl(from.downloadUrl())
                .links(from.links())
                .target(from.target())
                .submoduleGitUrl(from.submoduleGitUrl());
    }

    public GitHubContentFileBuilder type(final GitHubContentFileType type) {
        this.type = type;
        return this;
    }

    public GitHubContentFileBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitHubContentFileBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubContentFileBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubContentFileBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubContentFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubContentFileBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubContentFileBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubContentFileBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubContentFileBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubContentFileBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubContentFileBuilder links(final GitHubContentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubContentFileBuilder target(final String target) {
        this.target = target;
        return this;
    }

    public GitHubContentFileBuilder submoduleGitUrl(final String submoduleGitUrl) {
        this.submoduleGitUrl = submoduleGitUrl;
        return this;
    }

    public GitHubContentFile build() {
        return new GitHubContentFile(type, encoding, size, name, path, content, sha, url, gitUrl, htmlUrl, downloadUrl, links, target, submoduleGitUrl);
    }
}
