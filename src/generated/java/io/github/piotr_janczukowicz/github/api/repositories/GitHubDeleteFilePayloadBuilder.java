package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteFilePayloadBuilder {

    private String message;
    private String sha;
    private String branch;
    private GitHubDeleteFileAuthor committer;
    private GitHubDeleteFileAuthor author;

    private GitHubDeleteFilePayloadBuilder() {}

    public static GitHubDeleteFilePayloadBuilder builder() {
        return new GitHubDeleteFilePayloadBuilder();
    }

    public static GitHubDeleteFilePayloadBuilder builder(final GitHubDeleteFilePayload from) {
        return new GitHubDeleteFilePayloadBuilder()
                .message(from.message())
                .sha(from.sha())
                .branch(from.branch())
                .committer(from.committer())
                .author(from.author());
    }

    public GitHubDeleteFilePayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubDeleteFilePayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubDeleteFilePayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubDeleteFilePayloadBuilder committer(final GitHubDeleteFileAuthor committer) {
        this.committer = committer;
        return this;
    }

    public GitHubDeleteFilePayloadBuilder author(final GitHubDeleteFileAuthor author) {
        this.author = author;
        return this;
    }

    public GitHubDeleteFilePayload build() {
        return new GitHubDeleteFilePayload(message, sha, branch, committer, author);
    }
}
