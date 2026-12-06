package io.github.piotr_janczukowicz.github.api.licenses;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;

@Generated
public final class GitHubLicenseContentBuilder {

    private String name;
    private String path;
    private String sha;
    private long size;
    private String url;
    private String htmlUrl;
    private String gitUrl;
    private String downloadUrl;
    private String type;
    private String content;
    private String encoding;
    private GitHubLicenseContentLinks links;
    private GitHubLicenseSimple license;

    private GitHubLicenseContentBuilder() {}

    public static GitHubLicenseContentBuilder builder() {
        return new GitHubLicenseContentBuilder();
    }

    public static GitHubLicenseContentBuilder builder(final GitHubLicenseContent from) {
        return new GitHubLicenseContentBuilder()
                .name(from.name())
                .path(from.path())
                .sha(from.sha())
                .size(from.size())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .gitUrl(from.gitUrl())
                .downloadUrl(from.downloadUrl())
                .type(from.type())
                .content(from.content())
                .encoding(from.encoding())
                .links(from.links())
                .license(from.license());
    }

    public GitHubLicenseContentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubLicenseContentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubLicenseContentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubLicenseContentBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubLicenseContentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubLicenseContentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubLicenseContentBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubLicenseContentBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubLicenseContentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubLicenseContentBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubLicenseContentBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitHubLicenseContentBuilder links(final GitHubLicenseContentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubLicenseContentBuilder license(final GitHubLicenseSimple license) {
        this.license = license;
        return this;
    }

    public GitHubLicenseContent build() {
        return new GitHubLicenseContent(name, path, sha, size, url, htmlUrl, gitUrl, downloadUrl, type, content, encoding, links, license);
    }
}
