package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLinkWithTypeBuilder {

    private String href;
    private String type;

    private GitHubLinkWithTypeBuilder() {}

    public static GitHubLinkWithTypeBuilder builder() {
        return new GitHubLinkWithTypeBuilder();
    }

    public static GitHubLinkWithTypeBuilder builder(final GitHubLinkWithType from) {
        return new GitHubLinkWithTypeBuilder()
                .href(from.href())
                .type(from.type());
    }

    public GitHubLinkWithTypeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubLinkWithTypeBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubLinkWithType build() {
        return new GitHubLinkWithType(href, type);
    }
}
