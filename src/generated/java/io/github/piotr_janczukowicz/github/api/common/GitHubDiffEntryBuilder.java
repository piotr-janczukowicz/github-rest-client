package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiffEntryBuilder {

    private String sha;
    private String filename;
    private GitHubDiffEntryStatus status;
    private int additions;
    private int deletions;
    private int changes;
    private String blobUrl;
    private String rawUrl;
    private String contentsUrl;
    private String patch;
    private String previousFilename;

    private GitHubDiffEntryBuilder() {}

    public static GitHubDiffEntryBuilder builder() {
        return new GitHubDiffEntryBuilder();
    }

    public static GitHubDiffEntryBuilder builder(final GitHubDiffEntry from) {
        return new GitHubDiffEntryBuilder()
                .sha(from.sha())
                .filename(from.filename())
                .status(from.status())
                .additions(from.additions())
                .deletions(from.deletions())
                .changes(from.changes())
                .blobUrl(from.blobUrl())
                .rawUrl(from.rawUrl())
                .contentsUrl(from.contentsUrl())
                .patch(from.patch())
                .previousFilename(from.previousFilename());
    }

    public GitHubDiffEntryBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubDiffEntryBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitHubDiffEntryBuilder status(final GitHubDiffEntryStatus status) {
        this.status = status;
        return this;
    }

    public GitHubDiffEntryBuilder additions(final int additions) {
        this.additions = additions;
        return this;
    }

    public GitHubDiffEntryBuilder deletions(final int deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubDiffEntryBuilder changes(final int changes) {
        this.changes = changes;
        return this;
    }

    public GitHubDiffEntryBuilder blobUrl(final String blobUrl) {
        this.blobUrl = blobUrl;
        return this;
    }

    public GitHubDiffEntryBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitHubDiffEntryBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubDiffEntryBuilder patch(final String patch) {
        this.patch = patch;
        return this;
    }

    public GitHubDiffEntryBuilder previousFilename(final String previousFilename) {
        this.previousFilename = previousFilename;
        return this;
    }

    public GitHubDiffEntry build() {
        return new GitHubDiffEntry(sha, filename, status, additions, deletions, changes, blobUrl, rawUrl, contentsUrl, patch, previousFilename);
    }
}
