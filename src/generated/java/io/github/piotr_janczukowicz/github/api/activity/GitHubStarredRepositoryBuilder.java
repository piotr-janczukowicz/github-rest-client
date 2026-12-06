package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import java.time.Instant;

@Generated
public final class GitHubStarredRepositoryBuilder {

    private Instant starredAt;
    private GitHubRepository repo;

    private GitHubStarredRepositoryBuilder() {}

    public static GitHubStarredRepositoryBuilder builder() {
        return new GitHubStarredRepositoryBuilder();
    }

    public static GitHubStarredRepositoryBuilder builder(final GitHubStarredRepository from) {
        return new GitHubStarredRepositoryBuilder()
                .starredAt(from.starredAt())
                .repo(from.repo());
    }

    public GitHubStarredRepositoryBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubStarredRepositoryBuilder repo(final GitHubRepository repo) {
        this.repo = repo;
        return this;
    }

    public GitHubStarredRepository build() {
        return new GitHubStarredRepository(starredAt, repo);
    }
}
