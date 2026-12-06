package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSimpleCommitPersonBuilder {

    private String name;
    private String email;

    private GitHubSimpleCommitPersonBuilder() {}

    public static GitHubSimpleCommitPersonBuilder builder() {
        return new GitHubSimpleCommitPersonBuilder();
    }

    public static GitHubSimpleCommitPersonBuilder builder(final GitHubSimpleCommitPerson from) {
        return new GitHubSimpleCommitPersonBuilder()
                .name(from.name())
                .email(from.email());
    }

    public GitHubSimpleCommitPersonBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSimpleCommitPersonBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubSimpleCommitPerson build() {
        return new GitHubSimpleCommitPerson(name, email);
    }
}
