package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPageBuildStatusBuilder {

    private String url;
    private String status;

    private GitHubPageBuildStatusBuilder() {}

    public static GitHubPageBuildStatusBuilder builder() {
        return new GitHubPageBuildStatusBuilder();
    }

    public static GitHubPageBuildStatusBuilder builder(final GitHubPageBuildStatus from) {
        return new GitHubPageBuildStatusBuilder()
                .url(from.url())
                .status(from.status());
    }

    public GitHubPageBuildStatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPageBuildStatusBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubPageBuildStatus build() {
        return new GitHubPageBuildStatus(url, status);
    }
}
