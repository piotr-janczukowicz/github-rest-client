package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGitTagTaggerBuilder {

    private Instant date;
    private String email;
    private String name;

    private GitHubGitTagTaggerBuilder() {}

    public static GitHubGitTagTaggerBuilder builder() {
        return new GitHubGitTagTaggerBuilder();
    }

    public static GitHubGitTagTaggerBuilder builder(final GitHubGitTagTagger from) {
        return new GitHubGitTagTaggerBuilder()
                .date(from.date())
                .email(from.email())
                .name(from.name());
    }

    public GitHubGitTagTaggerBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubGitTagTaggerBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubGitTagTaggerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGitTagTagger build() {
        return new GitHubGitTagTagger(date, email, name);
    }
}
