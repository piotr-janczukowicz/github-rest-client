package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetStargazerCountForRepoResponseBuilder {

    private int count;

    private GitHubGetStargazerCountForRepoResponseBuilder() {}

    public static GitHubGetStargazerCountForRepoResponseBuilder builder() {
        return new GitHubGetStargazerCountForRepoResponseBuilder();
    }

    public static GitHubGetStargazerCountForRepoResponseBuilder builder(final GitHubGetStargazerCountForRepoResponse from) {
        return new GitHubGetStargazerCountForRepoResponseBuilder()
                .count(from.count());
    }

    public GitHubGetStargazerCountForRepoResponseBuilder count(final int count) {
        this.count = count;
        return this;
    }

    public GitHubGetStargazerCountForRepoResponse build() {
        return new GitHubGetStargazerCountForRepoResponse(count);
    }
}
