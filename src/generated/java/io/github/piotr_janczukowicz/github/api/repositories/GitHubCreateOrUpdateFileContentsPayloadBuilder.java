package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateOrUpdateFileContentsPayloadBuilder {

    private String message;
    private String content;
    private String sha;
    private String branch;
    private GitHubFileContentsAuthor committer;
    private GitHubFileContentsAuthor author;

    private GitHubCreateOrUpdateFileContentsPayloadBuilder() {}

    public static GitHubCreateOrUpdateFileContentsPayloadBuilder builder() {
        return new GitHubCreateOrUpdateFileContentsPayloadBuilder();
    }

    public static GitHubCreateOrUpdateFileContentsPayloadBuilder builder(final GitHubCreateOrUpdateFileContentsPayload from) {
        return new GitHubCreateOrUpdateFileContentsPayloadBuilder()
                .message(from.message())
                .content(from.content())
                .sha(from.sha())
                .branch(from.branch())
                .committer(from.committer())
                .author(from.author());
    }

    public GitHubCreateOrUpdateFileContentsPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCreateOrUpdateFileContentsPayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubCreateOrUpdateFileContentsPayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCreateOrUpdateFileContentsPayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubCreateOrUpdateFileContentsPayloadBuilder committer(final GitHubFileContentsAuthor committer) {
        this.committer = committer;
        return this;
    }

    public GitHubCreateOrUpdateFileContentsPayloadBuilder author(final GitHubFileContentsAuthor author) {
        this.author = author;
        return this;
    }

    public GitHubCreateOrUpdateFileContentsPayload build() {
        return new GitHubCreateOrUpdateFileContentsPayload(message, content, sha, branch, committer, author);
    }
}
