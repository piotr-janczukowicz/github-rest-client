package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiscussionReactionsBuilder {

    private int plusOne;
    private int minusOne;
    private int confused;
    private int eyes;
    private int heart;
    private int hooray;
    private int laugh;
    private int rocket;
    private int totalCount;
    private String url;

    private GitHubDiscussionReactionsBuilder() {}

    public static GitHubDiscussionReactionsBuilder builder() {
        return new GitHubDiscussionReactionsBuilder();
    }

    public static GitHubDiscussionReactionsBuilder builder(final GitHubDiscussionReactions from) {
        return new GitHubDiscussionReactionsBuilder()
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

    public GitHubDiscussionReactionsBuilder plusOne(final int plusOne) {
        this.plusOne = plusOne;
        return this;
    }

    public GitHubDiscussionReactionsBuilder minusOne(final int minusOne) {
        this.minusOne = minusOne;
        return this;
    }

    public GitHubDiscussionReactionsBuilder confused(final int confused) {
        this.confused = confused;
        return this;
    }

    public GitHubDiscussionReactionsBuilder eyes(final int eyes) {
        this.eyes = eyes;
        return this;
    }

    public GitHubDiscussionReactionsBuilder heart(final int heart) {
        this.heart = heart;
        return this;
    }

    public GitHubDiscussionReactionsBuilder hooray(final int hooray) {
        this.hooray = hooray;
        return this;
    }

    public GitHubDiscussionReactionsBuilder laugh(final int laugh) {
        this.laugh = laugh;
        return this;
    }

    public GitHubDiscussionReactionsBuilder rocket(final int rocket) {
        this.rocket = rocket;
        return this;
    }

    public GitHubDiscussionReactionsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubDiscussionReactionsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDiscussionReactions build() {
        return new GitHubDiscussionReactions(plusOne, minusOne, confused, eyes, heart, hooray, laugh, rocket, totalCount, url);
    }
}
