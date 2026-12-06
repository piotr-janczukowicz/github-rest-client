package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubGitUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;

@Generated
public final class GitHubCommitSearchResultItemBuilder {

    private String url;
    private String sha;
    private String htmlUrl;
    private String commentsUrl;
    private GitHubCommitSearchResultItemCommit commit;
    private GitHubSimpleUser author;
    private GitHubGitUser committer;
    private List<GitHubCommitSearchResultItemParent> parents;
    private GitHubMinimalRepository repository;
    private double score;
    private String nodeId;
    private List<GitHubSearchTextMatchItem> textMatches;

    private GitHubCommitSearchResultItemBuilder() {}

    public static GitHubCommitSearchResultItemBuilder builder() {
        return new GitHubCommitSearchResultItemBuilder();
    }

    public static GitHubCommitSearchResultItemBuilder builder(final GitHubCommitSearchResultItem from) {
        return new GitHubCommitSearchResultItemBuilder()
                .url(from.url())
                .sha(from.sha())
                .htmlUrl(from.htmlUrl())
                .commentsUrl(from.commentsUrl())
                .commit(from.commit())
                .author(from.author())
                .committer(from.committer())
                .parents(from.parents())
                .repository(from.repository())
                .score(from.score())
                .nodeId(from.nodeId())
                .textMatches(from.textMatches());
    }

    public GitHubCommitSearchResultItemBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder commit(final GitHubCommitSearchResultItemCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder author(final GitHubSimpleUser author) {
        this.author = author;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder committer(final GitHubGitUser committer) {
        this.committer = committer;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder parents(final List<GitHubCommitSearchResultItemParent> parents) {
        this.parents = parents;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder score(final double score) {
        this.score = score;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCommitSearchResultItemBuilder textMatches(final List<GitHubSearchTextMatchItem> textMatches) {
        this.textMatches = textMatches;
        return this;
    }

    public GitHubCommitSearchResultItem build() {
        return new GitHubCommitSearchResultItem(url, sha, htmlUrl, commentsUrl, commit, author, committer, parents, repository, score, nodeId, textMatches);
    }
}
