package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMapCommitAuthorPayloadBuilder {

    private String email;
    private String name;

    private GitHubMapCommitAuthorPayloadBuilder() {}

    public static GitHubMapCommitAuthorPayloadBuilder builder() {
        return new GitHubMapCommitAuthorPayloadBuilder();
    }

    public static GitHubMapCommitAuthorPayloadBuilder builder(final GitHubMapCommitAuthorPayload from) {
        return new GitHubMapCommitAuthorPayloadBuilder()
                .email(from.email())
                .name(from.name());
    }

    public GitHubMapCommitAuthorPayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubMapCommitAuthorPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubMapCommitAuthorPayload build() {
        return new GitHubMapCommitAuthorPayload(email, name);
    }
}
