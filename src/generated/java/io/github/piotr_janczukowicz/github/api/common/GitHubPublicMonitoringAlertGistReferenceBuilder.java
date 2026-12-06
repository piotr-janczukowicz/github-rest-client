package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPublicMonitoringAlertGistReferenceBuilder {

    private String id;
    private String htmlUrl;

    private GitHubPublicMonitoringAlertGistReferenceBuilder() {}

    public static GitHubPublicMonitoringAlertGistReferenceBuilder builder() {
        return new GitHubPublicMonitoringAlertGistReferenceBuilder();
    }

    public static GitHubPublicMonitoringAlertGistReferenceBuilder builder(final GitHubPublicMonitoringAlertGistReference from) {
        return new GitHubPublicMonitoringAlertGistReferenceBuilder()
                .id(from.id())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubPublicMonitoringAlertGistReferenceBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubPublicMonitoringAlertGistReferenceBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPublicMonitoringAlertGistReference build() {
        return new GitHubPublicMonitoringAlertGistReference(id, htmlUrl);
    }
}
