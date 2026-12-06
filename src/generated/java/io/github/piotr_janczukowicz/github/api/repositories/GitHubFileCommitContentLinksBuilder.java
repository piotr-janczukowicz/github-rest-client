package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFileCommitContentLinksBuilder {

    private String self;
    private String git;
    private String html;

    private GitHubFileCommitContentLinksBuilder() {}

    public static GitHubFileCommitContentLinksBuilder builder() {
        return new GitHubFileCommitContentLinksBuilder();
    }

    public static GitHubFileCommitContentLinksBuilder builder(final GitHubFileCommitContentLinks from) {
        return new GitHubFileCommitContentLinksBuilder()
                .self(from.self())
                .git(from.git())
                .html(from.html());
    }

    public GitHubFileCommitContentLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitHubFileCommitContentLinksBuilder git(final String git) {
        this.git = git;
        return this;
    }

    public GitHubFileCommitContentLinksBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public GitHubFileCommitContentLinks build() {
        return new GitHubFileCommitContentLinks(self, git, html);
    }
}
