package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubTimelineGitUserBuilder {

    private Instant date;
    private String email;
    private String name;

    private GitHubTimelineGitUserBuilder() {}

    public static GitHubTimelineGitUserBuilder builder() {
        return new GitHubTimelineGitUserBuilder();
    }

    public static GitHubTimelineGitUserBuilder builder(final GitHubTimelineGitUser from) {
        return new GitHubTimelineGitUserBuilder()
                .date(from.date())
                .email(from.email())
                .name(from.name());
    }

    public GitHubTimelineGitUserBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubTimelineGitUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubTimelineGitUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTimelineGitUser build() {
        return new GitHubTimelineGitUser(date, email, name);
    }
}
