package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContentSubmoduleBuilder {

    private GitHubContentSubmoduleType type;
    private String submoduleGitUrl;
    private long size;
    private String name;
    private String path;
    private String sha;
    private String url;
    private String gitUrl;
    private String htmlUrl;
    private String downloadUrl;
    private GitHubContentLinks links;

    private GitHubContentSubmoduleBuilder() {}

    public static GitHubContentSubmoduleBuilder builder() {
        return new GitHubContentSubmoduleBuilder();
    }

    public static GitHubContentSubmoduleBuilder builder(final GitHubContentSubmodule from) {
        return new GitHubContentSubmoduleBuilder()
                .type(from.type())
                .submoduleGitUrl(from.submoduleGitUrl())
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

    public GitHubContentSubmoduleBuilder type(final GitHubContentSubmoduleType type) {
        this.type = type;
        return this;
    }

    public GitHubContentSubmoduleBuilder submoduleGitUrl(final String submoduleGitUrl) {
        this.submoduleGitUrl = submoduleGitUrl;
        return this;
    }

    public GitHubContentSubmoduleBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubContentSubmoduleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubContentSubmoduleBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubContentSubmoduleBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubContentSubmoduleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubContentSubmoduleBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubContentSubmoduleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubContentSubmoduleBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubContentSubmoduleBuilder links(final GitHubContentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubContentSubmodule build() {
        return new GitHubContentSubmodule(type, submoduleGitUrl, size, name, path, sha, url, gitUrl, htmlUrl, downloadUrl, links);
    }
}
