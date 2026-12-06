package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCreateTagTaggerBuilder {

    private String name;
    private String email;
    private Instant date;

    private GitHubCreateTagTaggerBuilder() {}

    public static GitHubCreateTagTaggerBuilder builder() {
        return new GitHubCreateTagTaggerBuilder();
    }

    public static GitHubCreateTagTaggerBuilder builder(final GitHubCreateTagTagger from) {
        return new GitHubCreateTagTaggerBuilder()
                .name(from.name())
                .email(from.email())
                .date(from.date());
    }

    public GitHubCreateTagTaggerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateTagTaggerBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubCreateTagTaggerBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubCreateTagTagger build() {
        return new GitHubCreateTagTagger(name, email, date);
    }
}
