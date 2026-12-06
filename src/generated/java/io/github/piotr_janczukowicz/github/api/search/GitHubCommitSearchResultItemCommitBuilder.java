package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubGitUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubVerification;

@Generated
public final class GitHubCommitSearchResultItemCommitBuilder {

    private GitHubCommitSearchResultItemCommitAuthor author;
    private GitHubGitUser committer;
    private int commentCount;
    private String message;
    private GitHubCommitSearchResultItemCommitTree tree;
    private String url;
    private GitHubVerification verification;

    private GitHubCommitSearchResultItemCommitBuilder() {}

    public static GitHubCommitSearchResultItemCommitBuilder builder() {
        return new GitHubCommitSearchResultItemCommitBuilder();
    }

    public static GitHubCommitSearchResultItemCommitBuilder builder(final GitHubCommitSearchResultItemCommit from) {
        return new GitHubCommitSearchResultItemCommitBuilder()
                .author(from.author())
                .committer(from.committer())
                .commentCount(from.commentCount())
                .message(from.message())
                .tree(from.tree())
                .url(from.url())
                .verification(from.verification());
    }

    public GitHubCommitSearchResultItemCommitBuilder author(final GitHubCommitSearchResultItemCommitAuthor author) {
        this.author = author;
        return this;
    }

    public GitHubCommitSearchResultItemCommitBuilder committer(final GitHubGitUser committer) {
        this.committer = committer;
        return this;
    }

    public GitHubCommitSearchResultItemCommitBuilder commentCount(final int commentCount) {
        this.commentCount = commentCount;
        return this;
    }

    public GitHubCommitSearchResultItemCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCommitSearchResultItemCommitBuilder tree(final GitHubCommitSearchResultItemCommitTree tree) {
        this.tree = tree;
        return this;
    }

    public GitHubCommitSearchResultItemCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitSearchResultItemCommitBuilder verification(final GitHubVerification verification) {
        this.verification = verification;
        return this;
    }

    public GitHubCommitSearchResultItemCommit build() {
        return new GitHubCommitSearchResultItemCommit(author, committer, commentCount, message, tree, url, verification);
    }
}
