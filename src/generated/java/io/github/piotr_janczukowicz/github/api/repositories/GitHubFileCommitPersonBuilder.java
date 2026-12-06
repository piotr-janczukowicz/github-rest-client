package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubFileCommitPersonBuilder {

    private Instant date;
    private String name;
    private String email;

    private GitHubFileCommitPersonBuilder() {}

    public static GitHubFileCommitPersonBuilder builder() {
        return new GitHubFileCommitPersonBuilder();
    }

    public static GitHubFileCommitPersonBuilder builder(final GitHubFileCommitPerson from) {
        return new GitHubFileCommitPersonBuilder()
                .date(from.date())
                .name(from.name())
                .email(from.email());
    }

    public GitHubFileCommitPersonBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubFileCommitPersonBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubFileCommitPersonBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubFileCommitPerson build() {
        return new GitHubFileCommitPerson(date, name, email);
    }
}
