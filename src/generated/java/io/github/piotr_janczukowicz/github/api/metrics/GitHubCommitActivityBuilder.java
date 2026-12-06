package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCommitActivityBuilder {

    private List<Integer> days;
    private int total;
    private long week;

    private GitHubCommitActivityBuilder() {}

    public static GitHubCommitActivityBuilder builder() {
        return new GitHubCommitActivityBuilder();
    }

    public static GitHubCommitActivityBuilder builder(final GitHubCommitActivity from) {
        return new GitHubCommitActivityBuilder()
                .days(from.days())
                .total(from.total())
                .week(from.week());
    }

    public GitHubCommitActivityBuilder days(final List<Integer> days) {
        this.days = days;
        return this;
    }

    public GitHubCommitActivityBuilder total(final int total) {
        this.total = total;
        return this;
    }

    public GitHubCommitActivityBuilder week(final long week) {
        this.week = week;
        return this;
    }

    public GitHubCommitActivity build() {
        return new GitHubCommitActivity(days, total, week);
    }
}
