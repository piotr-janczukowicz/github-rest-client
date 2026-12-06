package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCommitSearchResultItemCommitAuthorBuilder {

    private String name;
    private String email;
    private Instant date;

    private GitHubCommitSearchResultItemCommitAuthorBuilder() {}

    public static GitHubCommitSearchResultItemCommitAuthorBuilder builder() {
        return new GitHubCommitSearchResultItemCommitAuthorBuilder();
    }

    public static GitHubCommitSearchResultItemCommitAuthorBuilder builder(final GitHubCommitSearchResultItemCommitAuthor from) {
        return new GitHubCommitSearchResultItemCommitAuthorBuilder()
                .name(from.name())
                .email(from.email())
                .date(from.date());
    }

    public GitHubCommitSearchResultItemCommitAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCommitSearchResultItemCommitAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubCommitSearchResultItemCommitAuthorBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubCommitSearchResultItemCommitAuthor build() {
        return new GitHubCommitSearchResultItemCommitAuthor(name, email, date);
    }
}
