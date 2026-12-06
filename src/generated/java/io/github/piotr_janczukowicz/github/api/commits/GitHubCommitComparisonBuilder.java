package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubDiffEntry;
import java.util.List;

@Generated
public final class GitHubCommitComparisonBuilder {

    private String url;
    private String htmlUrl;
    private String permalinkUrl;
    private String diffUrl;
    private String patchUrl;
    private GitHubCommit baseCommit;
    private GitHubCommit mergeBaseCommit;
    private GitHubCommitComparisonStatus status;
    private int aheadBy;
    private int behindBy;
    private int totalCommits;
    private List<GitHubCommit> commits;
    private List<GitHubDiffEntry> files;

    private GitHubCommitComparisonBuilder() {}

    public static GitHubCommitComparisonBuilder builder() {
        return new GitHubCommitComparisonBuilder();
    }

    public static GitHubCommitComparisonBuilder builder(final GitHubCommitComparison from) {
        return new GitHubCommitComparisonBuilder()
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .permalinkUrl(from.permalinkUrl())
                .diffUrl(from.diffUrl())
                .patchUrl(from.patchUrl())
                .baseCommit(from.baseCommit())
                .mergeBaseCommit(from.mergeBaseCommit())
                .status(from.status())
                .aheadBy(from.aheadBy())
                .behindBy(from.behindBy())
                .totalCommits(from.totalCommits())
                .commits(from.commits())
                .files(from.files());
    }

    public GitHubCommitComparisonBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitComparisonBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCommitComparisonBuilder permalinkUrl(final String permalinkUrl) {
        this.permalinkUrl = permalinkUrl;
        return this;
    }

    public GitHubCommitComparisonBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubCommitComparisonBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubCommitComparisonBuilder baseCommit(final GitHubCommit baseCommit) {
        this.baseCommit = baseCommit;
        return this;
    }

    public GitHubCommitComparisonBuilder mergeBaseCommit(final GitHubCommit mergeBaseCommit) {
        this.mergeBaseCommit = mergeBaseCommit;
        return this;
    }

    public GitHubCommitComparisonBuilder status(final GitHubCommitComparisonStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCommitComparisonBuilder aheadBy(final int aheadBy) {
        this.aheadBy = aheadBy;
        return this;
    }

    public GitHubCommitComparisonBuilder behindBy(final int behindBy) {
        this.behindBy = behindBy;
        return this;
    }

    public GitHubCommitComparisonBuilder totalCommits(final int totalCommits) {
        this.totalCommits = totalCommits;
        return this;
    }

    public GitHubCommitComparisonBuilder commits(final List<GitHubCommit> commits) {
        this.commits = commits;
        return this;
    }

    public GitHubCommitComparisonBuilder files(final List<GitHubDiffEntry> files) {
        this.files = files;
        return this;
    }

    public GitHubCommitComparison build() {
        return new GitHubCommitComparison(url, htmlUrl, permalinkUrl, diffUrl, patchUrl, baseCommit, mergeBaseCommit, status, aheadBy, behindBy, totalCommits, commits, files);
    }
}
