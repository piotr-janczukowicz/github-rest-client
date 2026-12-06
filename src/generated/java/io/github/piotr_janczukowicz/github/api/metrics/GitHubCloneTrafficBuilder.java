package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCloneTrafficBuilder {

    private int count;
    private int uniques;
    private List<GitHubTraffic> clones;

    private GitHubCloneTrafficBuilder() {}

    public static GitHubCloneTrafficBuilder builder() {
        return new GitHubCloneTrafficBuilder();
    }

    public static GitHubCloneTrafficBuilder builder(final GitHubCloneTraffic from) {
        return new GitHubCloneTrafficBuilder()
                .count(from.count())
                .uniques(from.uniques())
                .clones(from.clones());
    }

    public GitHubCloneTrafficBuilder count(final int count) {
        this.count = count;
        return this;
    }

    public GitHubCloneTrafficBuilder uniques(final int uniques) {
        this.uniques = uniques;
        return this;
    }

    public GitHubCloneTrafficBuilder clones(final List<GitHubTraffic> clones) {
        this.clones = clones;
        return this;
    }

    public GitHubCloneTraffic build() {
        return new GitHubCloneTraffic(count, uniques, clones);
    }
}
