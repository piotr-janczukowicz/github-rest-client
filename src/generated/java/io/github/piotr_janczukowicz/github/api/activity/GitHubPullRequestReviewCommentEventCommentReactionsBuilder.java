package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentEventCommentReactionsBuilder {

    private Integer plusOne;
    private Integer minusOne;
    private Integer confused;
    private Integer eyes;
    private Integer heart;
    private Integer hooray;
    private Integer laugh;
    private Integer rocket;
    private Integer totalCount;
    private String url;

    private GitHubPullRequestReviewCommentEventCommentReactionsBuilder() {}

    public static GitHubPullRequestReviewCommentEventCommentReactionsBuilder builder() {
        return new GitHubPullRequestReviewCommentEventCommentReactionsBuilder();
    }

    public static GitHubPullRequestReviewCommentEventCommentReactionsBuilder builder(final GitHubPullRequestReviewCommentEventCommentReactions from) {
        return new GitHubPullRequestReviewCommentEventCommentReactionsBuilder()
                .plusOne(from.plusOne())
                .minusOne(from.minusOne())
                .confused(from.confused())
                .eyes(from.eyes())
                .heart(from.heart())
                .hooray(from.hooray())
                .laugh(from.laugh())
                .rocket(from.rocket())
                .totalCount(from.totalCount())
                .url(from.url());
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder plusOne(final Integer plusOne) {
        this.plusOne = plusOne;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder minusOne(final Integer minusOne) {
        this.minusOne = minusOne;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder confused(final Integer confused) {
        this.confused = confused;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder eyes(final Integer eyes) {
        this.eyes = eyes;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder heart(final Integer heart) {
        this.heart = heart;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder hooray(final Integer hooray) {
        this.hooray = hooray;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder laugh(final Integer laugh) {
        this.laugh = laugh;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder rocket(final Integer rocket) {
        this.rocket = rocket;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactionsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentReactions build() {
        return new GitHubPullRequestReviewCommentEventCommentReactions(plusOne, minusOne, confused, eyes, heart, hooray, laugh, rocket, totalCount, url);
    }
}
