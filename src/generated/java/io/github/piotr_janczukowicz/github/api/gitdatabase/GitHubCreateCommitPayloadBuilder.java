package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateCommitPayloadBuilder {

    private String message;
    private String tree;
    private List<String> parents;
    private GitHubCreateCommitAuthor author;
    private GitHubCreateCommitCommitter committer;
    private String signature;

    private GitHubCreateCommitPayloadBuilder() {}

    public static GitHubCreateCommitPayloadBuilder builder() {
        return new GitHubCreateCommitPayloadBuilder();
    }

    public static GitHubCreateCommitPayloadBuilder builder(final GitHubCreateCommitPayload from) {
        return new GitHubCreateCommitPayloadBuilder()
                .message(from.message())
                .tree(from.tree())
                .parents(from.parents())
                .author(from.author())
                .committer(from.committer())
                .signature(from.signature());
    }

    public GitHubCreateCommitPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCreateCommitPayloadBuilder tree(final String tree) {
        this.tree = tree;
        return this;
    }

    public GitHubCreateCommitPayloadBuilder parents(final List<String> parents) {
        this.parents = parents;
        return this;
    }

    public GitHubCreateCommitPayloadBuilder author(final GitHubCreateCommitAuthor author) {
        this.author = author;
        return this;
    }

    public GitHubCreateCommitPayloadBuilder committer(final GitHubCreateCommitCommitter committer) {
        this.committer = committer;
        return this;
    }

    public GitHubCreateCommitPayloadBuilder signature(final String signature) {
        this.signature = signature;
        return this;
    }

    public GitHubCreateCommitPayload build() {
        return new GitHubCreateCommitPayload(message, tree, parents, author, committer, signature);
    }
}
