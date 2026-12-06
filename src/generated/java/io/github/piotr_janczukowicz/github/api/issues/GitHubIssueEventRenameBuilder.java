package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueEventRenameBuilder {

    private String from;
    private String to;

    private GitHubIssueEventRenameBuilder() {}

    public static GitHubIssueEventRenameBuilder builder() {
        return new GitHubIssueEventRenameBuilder();
    }

    public static GitHubIssueEventRenameBuilder builder(final GitHubIssueEventRename source) {
        return new GitHubIssueEventRenameBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitHubIssueEventRenameBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitHubIssueEventRenameBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitHubIssueEventRename build() {
        return new GitHubIssueEventRename(from, to);
    }
}
