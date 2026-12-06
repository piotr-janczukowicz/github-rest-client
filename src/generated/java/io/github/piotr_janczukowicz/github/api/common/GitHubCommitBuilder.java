package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCommitBuilder {

    private String url;
    private String sha;
    private String nodeId;
    private String htmlUrl;
    private String commentsUrl;
    private GitHubCommitDetail commit;
    private GitHubSimpleUser author;
    private GitHubSimpleUser committer;
    private List<GitHubCommitParent> parents;
    private GitHubCommitStats stats;
    private List<GitHubDiffEntry> files;

    private GitHubCommitBuilder() {}

    public static GitHubCommitBuilder builder() {
        return new GitHubCommitBuilder();
    }

    public static GitHubCommitBuilder builder(final GitHubCommit from) {
        return new GitHubCommitBuilder()
                .url(from.url())
                .sha(from.sha())
                .nodeId(from.nodeId())
                .htmlUrl(from.htmlUrl())
                .commentsUrl(from.commentsUrl())
                .commit(from.commit())
                .author(from.author())
                .committer(from.committer())
                .parents(from.parents())
                .stats(from.stats())
                .files(from.files());
    }

    public GitHubCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCommitBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCommitBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCommitBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubCommitBuilder commit(final GitHubCommitDetail commit) {
        this.commit = commit;
        return this;
    }

    public GitHubCommitBuilder author(final GitHubSimpleUser author) {
        this.author = author;
        return this;
    }

    public GitHubCommitBuilder committer(final GitHubSimpleUser committer) {
        this.committer = committer;
        return this;
    }

    public GitHubCommitBuilder parents(final List<GitHubCommitParent> parents) {
        this.parents = parents;
        return this;
    }

    public GitHubCommitBuilder stats(final GitHubCommitStats stats) {
        this.stats = stats;
        return this;
    }

    public GitHubCommitBuilder files(final List<GitHubDiffEntry> files) {
        this.files = files;
        return this;
    }

    public GitHubCommit build() {
        return new GitHubCommit(url, sha, nodeId, htmlUrl, commentsUrl, commit, author, committer, parents, stats, files);
    }
}
