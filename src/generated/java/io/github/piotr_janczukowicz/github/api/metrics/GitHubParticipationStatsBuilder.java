package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubParticipationStatsBuilder {

    private List<Integer> all;
    private List<Integer> owner;

    private GitHubParticipationStatsBuilder() {}

    public static GitHubParticipationStatsBuilder builder() {
        return new GitHubParticipationStatsBuilder();
    }

    public static GitHubParticipationStatsBuilder builder(final GitHubParticipationStats from) {
        return new GitHubParticipationStatsBuilder()
                .all(from.all())
                .owner(from.owner());
    }

    public GitHubParticipationStatsBuilder all(final List<Integer> all) {
        this.all = all;
        return this;
    }

    public GitHubParticipationStatsBuilder owner(final List<Integer> owner) {
        this.owner = owner;
        return this;
    }

    public GitHubParticipationStats build() {
        return new GitHubParticipationStats(all, owner);
    }
}
