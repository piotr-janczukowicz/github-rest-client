package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCreateCommitAuthorBuilder {

    private String name;
    private String email;
    private Instant date;

    private GitHubCreateCommitAuthorBuilder() {}

    public static GitHubCreateCommitAuthorBuilder builder() {
        return new GitHubCreateCommitAuthorBuilder();
    }

    public static GitHubCreateCommitAuthorBuilder builder(final GitHubCreateCommitAuthor from) {
        return new GitHubCreateCommitAuthorBuilder()
                .name(from.name())
                .email(from.email())
                .date(from.date());
    }

    public GitHubCreateCommitAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCommitAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubCreateCommitAuthorBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubCreateCommitAuthor build() {
        return new GitHubCreateCommitAuthor(name, email, date);
    }
}
