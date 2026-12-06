package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCvssScoreBuilder {

    private String vectorString;
    private Double score;

    private GitHubCvssScoreBuilder() {}

    public static GitHubCvssScoreBuilder builder() {
        return new GitHubCvssScoreBuilder();
    }

    public static GitHubCvssScoreBuilder builder(final GitHubCvssScore from) {
        return new GitHubCvssScoreBuilder()
                .vectorString(from.vectorString())
                .score(from.score());
    }

    public GitHubCvssScoreBuilder vectorString(final String vectorString) {
        this.vectorString = vectorString;
        return this;
    }

    public GitHubCvssScoreBuilder score(final Double score) {
        this.score = score;
        return this;
    }

    public GitHubCvssScore build() {
        return new GitHubCvssScore(vectorString, score);
    }
}
