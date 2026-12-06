package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReactionRollupBuilder {

    private String url;
    private int totalCount;
    private int plusOne;
    private int minusOne;
    private int laugh;
    private int confused;
    private int heart;
    private int hooray;
    private int eyes;
    private int rocket;

    private GitHubReactionRollupBuilder() {}

    public static GitHubReactionRollupBuilder builder() {
        return new GitHubReactionRollupBuilder();
    }

    public static GitHubReactionRollupBuilder builder(final GitHubReactionRollup from) {
        return new GitHubReactionRollupBuilder()
                .url(from.url())
                .totalCount(from.totalCount())
                .plusOne(from.plusOne())
                .minusOne(from.minusOne())
                .laugh(from.laugh())
                .confused(from.confused())
                .heart(from.heart())
                .hooray(from.hooray())
                .eyes(from.eyes())
                .rocket(from.rocket());
    }

    public GitHubReactionRollupBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubReactionRollupBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubReactionRollupBuilder plusOne(final int plusOne) {
        this.plusOne = plusOne;
        return this;
    }

    public GitHubReactionRollupBuilder minusOne(final int minusOne) {
        this.minusOne = minusOne;
        return this;
    }

    public GitHubReactionRollupBuilder laugh(final int laugh) {
        this.laugh = laugh;
        return this;
    }

    public GitHubReactionRollupBuilder confused(final int confused) {
        this.confused = confused;
        return this;
    }

    public GitHubReactionRollupBuilder heart(final int heart) {
        this.heart = heart;
        return this;
    }

    public GitHubReactionRollupBuilder hooray(final int hooray) {
        this.hooray = hooray;
        return this;
    }

    public GitHubReactionRollupBuilder eyes(final int eyes) {
        this.eyes = eyes;
        return this;
    }

    public GitHubReactionRollupBuilder rocket(final int rocket) {
        this.rocket = rocket;
        return this;
    }

    public GitHubReactionRollup build() {
        return new GitHubReactionRollup(url, totalCount, plusOne, minusOne, laugh, confused, heart, hooray, eyes, rocket);
    }
}
