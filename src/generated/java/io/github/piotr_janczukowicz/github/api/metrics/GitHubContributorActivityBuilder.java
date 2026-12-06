package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;

@Generated
public final class GitHubContributorActivityBuilder {

    private GitHubSimpleUser author;
    private int total;
    private List<GitHubContributorActivityWeek> weeks;

    private GitHubContributorActivityBuilder() {}

    public static GitHubContributorActivityBuilder builder() {
        return new GitHubContributorActivityBuilder();
    }

    public static GitHubContributorActivityBuilder builder(final GitHubContributorActivity from) {
        return new GitHubContributorActivityBuilder()
                .author(from.author())
                .total(from.total())
                .weeks(from.weeks());
    }

    public GitHubContributorActivityBuilder author(final GitHubSimpleUser author) {
        this.author = author;
        return this;
    }

    public GitHubContributorActivityBuilder total(final int total) {
        this.total = total;
        return this;
    }

    public GitHubContributorActivityBuilder weeks(final List<GitHubContributorActivityWeek> weeks) {
        this.weeks = weeks;
        return this;
    }

    public GitHubContributorActivity build() {
        return new GitHubContributorActivity(author, total, weeks);
    }
}
