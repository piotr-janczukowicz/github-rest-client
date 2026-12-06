package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPagesDeploymentBuilder {

    private GitHubPagesDeploymentId id;
    private String statusUrl;
    private String pageUrl;
    private String previewUrl;

    private GitHubPagesDeploymentBuilder() {}

    public static GitHubPagesDeploymentBuilder builder() {
        return new GitHubPagesDeploymentBuilder();
    }

    public static GitHubPagesDeploymentBuilder builder(final GitHubPagesDeployment from) {
        return new GitHubPagesDeploymentBuilder()
                .id(from.id())
                .statusUrl(from.statusUrl())
                .pageUrl(from.pageUrl())
                .previewUrl(from.previewUrl());
    }

    public GitHubPagesDeploymentBuilder id(final GitHubPagesDeploymentId id) {
        this.id = id;
        return this;
    }

    public GitHubPagesDeploymentBuilder statusUrl(final String statusUrl) {
        this.statusUrl = statusUrl;
        return this;
    }

    public GitHubPagesDeploymentBuilder pageUrl(final String pageUrl) {
        this.pageUrl = pageUrl;
        return this;
    }

    public GitHubPagesDeploymentBuilder previewUrl(final String previewUrl) {
        this.previewUrl = previewUrl;
        return this;
    }

    public GitHubPagesDeployment build() {
        return new GitHubPagesDeployment(id, statusUrl, pageUrl, previewUrl);
    }
}
