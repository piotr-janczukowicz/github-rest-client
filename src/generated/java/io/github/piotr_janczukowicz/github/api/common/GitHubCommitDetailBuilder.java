package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitDetailBuilder {

    private String url;
    private GitHubGitUser author;
    private GitHubGitUser committer;
    private String message;
    private int commentCount;
    private GitHubCommitTree tree;
    private GitHubVerification verification;

    private GitHubCommitDetailBuilder() {}

    public static GitHubCommitDetailBuilder builder() {
        return new GitHubCommitDetailBuilder();
    }

    public static GitHubCommitDetailBuilder builder(final GitHubCommitDetail from) {
        return new GitHubCommitDetailBuilder()
                .url(from.url())
                .author(from.author())
                .committer(from.committer())
                .message(from.message())
                .commentCount(from.commentCount())
                .tree(from.tree())
                .verification(from.verification());
    }

    public GitHubCommitDetailBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitDetailBuilder author(final GitHubGitUser author) {
        this.author = author;
        return this;
    }

    public GitHubCommitDetailBuilder committer(final GitHubGitUser committer) {
        this.committer = committer;
        return this;
    }

    public GitHubCommitDetailBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCommitDetailBuilder commentCount(final int commentCount) {
        this.commentCount = commentCount;
        return this;
    }

    public GitHubCommitDetailBuilder tree(final GitHubCommitTree tree) {
        this.tree = tree;
        return this;
    }

    public GitHubCommitDetailBuilder verification(final GitHubVerification verification) {
        this.verification = verification;
        return this;
    }

    public GitHubCommitDetail build() {
        return new GitHubCommitDetail(url, author, committer, message, commentCount, tree, verification);
    }
}
