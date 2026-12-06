package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteFileAuthorBuilder {

    private String name;
    private String email;

    private GitHubDeleteFileAuthorBuilder() {}

    public static GitHubDeleteFileAuthorBuilder builder() {
        return new GitHubDeleteFileAuthorBuilder();
    }

    public static GitHubDeleteFileAuthorBuilder builder(final GitHubDeleteFileAuthor from) {
        return new GitHubDeleteFileAuthorBuilder()
                .name(from.name())
                .email(from.email());
    }

    public GitHubDeleteFileAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDeleteFileAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubDeleteFileAuthor build() {
        return new GitHubDeleteFileAuthor(name, email);
    }
}
