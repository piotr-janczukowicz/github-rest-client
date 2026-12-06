package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGitUserBuilder {

    private String name;
    private String email;
    private Instant date;

    private GitHubGitUserBuilder() {}

    public static GitHubGitUserBuilder builder() {
        return new GitHubGitUserBuilder();
    }

    public static GitHubGitUserBuilder builder(final GitHubGitUser from) {
        return new GitHubGitUserBuilder()
                .name(from.name())
                .email(from.email())
                .date(from.date());
    }

    public GitHubGitUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGitUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubGitUserBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubGitUser build() {
        return new GitHubGitUser(name, email, date);
    }
}
