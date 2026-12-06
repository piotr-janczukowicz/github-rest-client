package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContentLinksBuilder {

    private String git;
    private String html;
    private String self;

    private GitHubContentLinksBuilder() {}

    public static GitHubContentLinksBuilder builder() {
        return new GitHubContentLinksBuilder();
    }

    public static GitHubContentLinksBuilder builder(final GitHubContentLinks from) {
        return new GitHubContentLinksBuilder()
                .git(from.git())
                .html(from.html())
                .self(from.self());
    }

    public GitHubContentLinksBuilder git(final String git) {
        this.git = git;
        return this;
    }

    public GitHubContentLinksBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public GitHubContentLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitHubContentLinks build() {
        return new GitHubContentLinks(git, html, self);
    }
}
