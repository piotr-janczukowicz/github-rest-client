package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGitCommitBuilder {

    private String sha;
    private String nodeId;
    private String url;
    private GitHubGitCommitUser author;
    private GitHubGitCommitUser committer;
    private String message;
    private GitHubGitCommitTree tree;
    private List<GitHubGitCommitParent> parents;
    private GitHubGitCommitVerification verification;
    private String htmlUrl;

    private GitHubGitCommitBuilder() {}

    public static GitHubGitCommitBuilder builder() {
        return new GitHubGitCommitBuilder();
    }

    public static GitHubGitCommitBuilder builder(final GitHubGitCommit from) {
        return new GitHubGitCommitBuilder()
                .sha(from.sha())
                .nodeId(from.nodeId())
                .url(from.url())
                .author(from.author())
                .committer(from.committer())
                .message(from.message())
                .tree(from.tree())
                .parents(from.parents())
                .verification(from.verification())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubGitCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGitCommitBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubGitCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitCommitBuilder author(final GitHubGitCommitUser author) {
        this.author = author;
        return this;
    }

    public GitHubGitCommitBuilder committer(final GitHubGitCommitUser committer) {
        this.committer = committer;
        return this;
    }

    public GitHubGitCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubGitCommitBuilder tree(final GitHubGitCommitTree tree) {
        this.tree = tree;
        return this;
    }

    public GitHubGitCommitBuilder parents(final List<GitHubGitCommitParent> parents) {
        this.parents = parents;
        return this;
    }

    public GitHubGitCommitBuilder verification(final GitHubGitCommitVerification verification) {
        this.verification = verification;
        return this;
    }

    public GitHubGitCommitBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubGitCommit build() {
        return new GitHubGitCommit(sha, nodeId, url, author, committer, message, tree, parents, verification, htmlUrl);
    }
}
