package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGitCommitUserBuilder {

    private Instant date;
    private String email;
    private String name;

    private GitHubGitCommitUserBuilder() {}

    public static GitHubGitCommitUserBuilder builder() {
        return new GitHubGitCommitUserBuilder();
    }

    public static GitHubGitCommitUserBuilder builder(final GitHubGitCommitUser from) {
        return new GitHubGitCommitUserBuilder()
                .date(from.date())
                .email(from.email())
                .name(from.name());
    }

    public GitHubGitCommitUserBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubGitCommitUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubGitCommitUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGitCommitUser build() {
        return new GitHubGitCommitUser(date, email, name);
    }
}
