package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLinkBuilder {

    private String href;

    private GitHubLinkBuilder() {}

    public static GitHubLinkBuilder builder() {
        return new GitHubLinkBuilder();
    }

    public static GitHubLinkBuilder builder(final GitHubLink from) {
        return new GitHubLinkBuilder()
                .href(from.href());
    }

    public GitHubLinkBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubLink build() {
        return new GitHubLink(href);
    }
}
