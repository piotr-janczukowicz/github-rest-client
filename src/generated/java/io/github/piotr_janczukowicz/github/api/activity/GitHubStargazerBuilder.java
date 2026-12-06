package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubStargazerBuilder {

    private Instant starredAt;
    private GitHubSimpleUser user;

    private GitHubStargazerBuilder() {}

    public static GitHubStargazerBuilder builder() {
        return new GitHubStargazerBuilder();
    }

    public static GitHubStargazerBuilder builder(final GitHubStargazer from) {
        return new GitHubStargazerBuilder()
                .starredAt(from.starredAt())
                .user(from.user());
    }

    public GitHubStargazerBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubStargazerBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubStargazer build() {
        return new GitHubStargazer(starredAt, user);
    }
}
