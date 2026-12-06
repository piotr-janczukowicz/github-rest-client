package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributorActivityWeekBuilder {

    private Long w;
    private Integer a;
    private Integer d;
    private Integer c;

    private GitHubContributorActivityWeekBuilder() {}

    public static GitHubContributorActivityWeekBuilder builder() {
        return new GitHubContributorActivityWeekBuilder();
    }

    public static GitHubContributorActivityWeekBuilder builder(final GitHubContributorActivityWeek from) {
        return new GitHubContributorActivityWeekBuilder()
                .w(from.w())
                .a(from.a())
                .d(from.d())
                .c(from.c());
    }

    public GitHubContributorActivityWeekBuilder w(final Long w) {
        this.w = w;
        return this;
    }

    public GitHubContributorActivityWeekBuilder a(final Integer a) {
        this.a = a;
        return this;
    }

    public GitHubContributorActivityWeekBuilder d(final Integer d) {
        this.d = d;
        return this;
    }

    public GitHubContributorActivityWeekBuilder c(final Integer c) {
        this.c = c;
        return this;
    }

    public GitHubContributorActivityWeek build() {
        return new GitHubContributorActivityWeek(w, a, d, c);
    }
}
