package io.github.piotr_janczukowicz.github.api.licenses;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLicenseBuilder {

    private String key;
    private String name;
    private String spdxId;
    private String url;
    private String nodeId;
    private String htmlUrl;
    private String description;
    private String implementation;
    private List<String> permissions;
    private List<String> conditions;
    private List<String> limitations;
    private String body;
    private boolean featured;

    private GitHubLicenseBuilder() {}

    public static GitHubLicenseBuilder builder() {
        return new GitHubLicenseBuilder();
    }

    public static GitHubLicenseBuilder builder(final GitHubLicense from) {
        return new GitHubLicenseBuilder()
                .key(from.key())
                .name(from.name())
                .spdxId(from.spdxId())
                .url(from.url())
                .nodeId(from.nodeId())
                .htmlUrl(from.htmlUrl())
                .description(from.description())
                .implementation(from.implementation())
                .permissions(from.permissions())
                .conditions(from.conditions())
                .limitations(from.limitations())
                .body(from.body())
                .featured(from.featured());
    }

    public GitHubLicenseBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubLicenseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubLicenseBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubLicenseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubLicenseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubLicenseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubLicenseBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubLicenseBuilder implementation(final String implementation) {
        this.implementation = implementation;
        return this;
    }

    public GitHubLicenseBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubLicenseBuilder conditions(final List<String> conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubLicenseBuilder limitations(final List<String> limitations) {
        this.limitations = limitations;
        return this;
    }

    public GitHubLicenseBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubLicenseBuilder featured(final boolean featured) {
        this.featured = featured;
        return this;
    }

    public GitHubLicense build() {
        return new GitHubLicense(key, name, spdxId, url, nodeId, htmlUrl, description, implementation, permissions, conditions, limitations, body, featured);
    }
}
