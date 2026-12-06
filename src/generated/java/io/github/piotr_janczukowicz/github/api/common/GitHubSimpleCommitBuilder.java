package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubSimpleCommitBuilder {

    private String id;
    private String treeId;
    private String message;
    private Instant timestamp;
    private GitHubSimpleCommitPerson author;
    private GitHubSimpleCommitPerson committer;

    private GitHubSimpleCommitBuilder() {}

    public static GitHubSimpleCommitBuilder builder() {
        return new GitHubSimpleCommitBuilder();
    }

    public static GitHubSimpleCommitBuilder builder(final GitHubSimpleCommit from) {
        return new GitHubSimpleCommitBuilder()
                .id(from.id())
                .treeId(from.treeId())
                .message(from.message())
                .timestamp(from.timestamp())
                .author(from.author())
                .committer(from.committer());
    }

    public GitHubSimpleCommitBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubSimpleCommitBuilder treeId(final String treeId) {
        this.treeId = treeId;
        return this;
    }

    public GitHubSimpleCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubSimpleCommitBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubSimpleCommitBuilder author(final GitHubSimpleCommitPerson author) {
        this.author = author;
        return this;
    }

    public GitHubSimpleCommitBuilder committer(final GitHubSimpleCommitPerson committer) {
        this.committer = committer;
        return this;
    }

    public GitHubSimpleCommit build() {
        return new GitHubSimpleCommit(id, treeId, message, timestamp, author, committer);
    }
}
