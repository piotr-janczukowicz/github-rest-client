package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMinimalRepositoryLicenseBuilder {

    private String key;
    private String name;
    private String spdxId;
    private String url;
    private String nodeId;

    private GitHubMinimalRepositoryLicenseBuilder() {}

    public static GitHubMinimalRepositoryLicenseBuilder builder() {
        return new GitHubMinimalRepositoryLicenseBuilder();
    }

    public static GitHubMinimalRepositoryLicenseBuilder builder(final GitHubMinimalRepositoryLicense from) {
        return new GitHubMinimalRepositoryLicenseBuilder()
                .key(from.key())
                .name(from.name())
                .spdxId(from.spdxId())
                .url(from.url())
                .nodeId(from.nodeId());
    }

    public GitHubMinimalRepositoryLicenseBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubMinimalRepositoryLicenseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubMinimalRepositoryLicenseBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubMinimalRepositoryLicenseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubMinimalRepositoryLicenseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubMinimalRepositoryLicense build() {
        return new GitHubMinimalRepositoryLicense(key, name, spdxId, url, nodeId);
    }
}
