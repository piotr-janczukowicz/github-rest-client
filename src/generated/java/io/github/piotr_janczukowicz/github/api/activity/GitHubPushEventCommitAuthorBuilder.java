package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPushEventCommitAuthorBuilder {

    private String name;
    private String email;

    private GitHubPushEventCommitAuthorBuilder() {}

    public static GitHubPushEventCommitAuthorBuilder builder() {
        return new GitHubPushEventCommitAuthorBuilder();
    }

    public static GitHubPushEventCommitAuthorBuilder builder(final GitHubPushEventCommitAuthor from) {
        return new GitHubPushEventCommitAuthorBuilder()
                .name(from.name())
                .email(from.email());
    }

    public GitHubPushEventCommitAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPushEventCommitAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubPushEventCommitAuthor build() {
        return new GitHubPushEventCommitAuthor(name, email);
    }
}
