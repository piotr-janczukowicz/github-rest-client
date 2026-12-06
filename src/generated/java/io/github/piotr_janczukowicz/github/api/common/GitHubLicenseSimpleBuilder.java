package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLicenseSimpleBuilder {

    private String key;
    private String name;
    private String url;
    private String spdxId;
    private String nodeId;
    private String htmlUrl;

    private GitHubLicenseSimpleBuilder() {}

    public static GitHubLicenseSimpleBuilder builder() {
        return new GitHubLicenseSimpleBuilder();
    }

    public static GitHubLicenseSimpleBuilder builder(final GitHubLicenseSimple from) {
        return new GitHubLicenseSimpleBuilder()
                .key(from.key())
                .name(from.name())
                .url(from.url())
                .spdxId(from.spdxId())
                .nodeId(from.nodeId())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubLicenseSimpleBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubLicenseSimpleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubLicenseSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubLicenseSimpleBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubLicenseSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubLicenseSimpleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubLicenseSimple build() {
        return new GitHubLicenseSimple(key, name, url, spdxId, nodeId, htmlUrl);
    }
}
