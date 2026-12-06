package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsPolicyLinkBuilder {

    private String href;

    private GitHubActionsPolicyLinkBuilder() {}

    public static GitHubActionsPolicyLinkBuilder builder() {
        return new GitHubActionsPolicyLinkBuilder();
    }

    public static GitHubActionsPolicyLinkBuilder builder(final GitHubActionsPolicyLink from) {
        return new GitHubActionsPolicyLinkBuilder()
                .href(from.href());
    }

    public GitHubActionsPolicyLinkBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubActionsPolicyLink build() {
        return new GitHubActionsPolicyLink(href);
    }
}
