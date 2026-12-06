package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubFileContentsAuthorBuilder {

    private String name;
    private String email;
    private Instant date;

    private GitHubFileContentsAuthorBuilder() {}

    public static GitHubFileContentsAuthorBuilder builder() {
        return new GitHubFileContentsAuthorBuilder();
    }

    public static GitHubFileContentsAuthorBuilder builder(final GitHubFileContentsAuthor from) {
        return new GitHubFileContentsAuthorBuilder()
                .name(from.name())
                .email(from.email())
                .date(from.date());
    }

    public GitHubFileContentsAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubFileContentsAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubFileContentsAuthorBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubFileContentsAuthor build() {
        return new GitHubFileContentsAuthor(name, email, date);
    }
}
