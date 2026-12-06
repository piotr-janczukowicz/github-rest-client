package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubFileCommitResultBuilder {

    private String sha;
    private String nodeId;
    private String url;
    private String htmlUrl;
    private GitHubFileCommitPerson author;
    private GitHubFileCommitPerson committer;
    private String message;
    private GitHubFileCommitTree tree;
    private List<GitHubFileCommitParent> parents;
    private GitHubFileCommitResultVerification verification;

    private GitHubFileCommitResultBuilder() {}

    public static GitHubFileCommitResultBuilder builder() {
        return new GitHubFileCommitResultBuilder();
    }

    public static GitHubFileCommitResultBuilder builder(final GitHubFileCommitResult from) {
        return new GitHubFileCommitResultBuilder()
                .sha(from.sha())
                .nodeId(from.nodeId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .author(from.author())
                .committer(from.committer())
                .message(from.message())
                .tree(from.tree())
                .parents(from.parents())
                .verification(from.verification());
    }

    public GitHubFileCommitResultBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubFileCommitResultBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubFileCommitResultBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubFileCommitResultBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubFileCommitResultBuilder author(final GitHubFileCommitPerson author) {
        this.author = author;
        return this;
    }

    public GitHubFileCommitResultBuilder committer(final GitHubFileCommitPerson committer) {
        this.committer = committer;
        return this;
    }

    public GitHubFileCommitResultBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubFileCommitResultBuilder tree(final GitHubFileCommitTree tree) {
        this.tree = tree;
        return this;
    }

    public GitHubFileCommitResultBuilder parents(final List<GitHubFileCommitParent> parents) {
        this.parents = parents;
        return this;
    }

    public GitHubFileCommitResultBuilder verification(final GitHubFileCommitResultVerification verification) {
        this.verification = verification;
        return this;
    }

    public GitHubFileCommitResult build() {
        return new GitHubFileCommitResult(sha, nodeId, url, htmlUrl, author, committer, message, tree, parents, verification);
    }
}
