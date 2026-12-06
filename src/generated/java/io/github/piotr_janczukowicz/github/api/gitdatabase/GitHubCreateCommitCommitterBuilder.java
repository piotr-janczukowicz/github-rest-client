package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCreateCommitCommitterBuilder {

    private String name;
    private String email;
    private Instant date;

    private GitHubCreateCommitCommitterBuilder() {}

    public static GitHubCreateCommitCommitterBuilder builder() {
        return new GitHubCreateCommitCommitterBuilder();
    }

    public static GitHubCreateCommitCommitterBuilder builder(final GitHubCreateCommitCommitter from) {
        return new GitHubCreateCommitCommitterBuilder()
                .name(from.name())
                .email(from.email())
                .date(from.date());
    }

    public GitHubCreateCommitCommitterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCommitCommitterBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubCreateCommitCommitterBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubCreateCommitCommitter build() {
        return new GitHubCreateCommitCommitter(name, email, date);
    }
}
