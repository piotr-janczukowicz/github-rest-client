package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubStargazerHistoryBuilder {

    private List<Integer> days;
    private int total;
    private long week;

    private GitHubStargazerHistoryBuilder() {}

    public static GitHubStargazerHistoryBuilder builder() {
        return new GitHubStargazerHistoryBuilder();
    }

    public static GitHubStargazerHistoryBuilder builder(final GitHubStargazerHistory from) {
        return new GitHubStargazerHistoryBuilder()
                .days(from.days())
                .total(from.total())
                .week(from.week());
    }

    public GitHubStargazerHistoryBuilder days(final List<Integer> days) {
        this.days = days;
        return this;
    }

    public GitHubStargazerHistoryBuilder total(final int total) {
        this.total = total;
        return this;
    }

    public GitHubStargazerHistoryBuilder week(final long week) {
        this.week = week;
        return this;
    }

    public GitHubStargazerHistory build() {
        return new GitHubStargazerHistory(days, total, week);
    }
}
