package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubViewTrafficBuilder {

    private int count;
    private int uniques;
    private List<GitHubTraffic> views;

    private GitHubViewTrafficBuilder() {}

    public static GitHubViewTrafficBuilder builder() {
        return new GitHubViewTrafficBuilder();
    }

    public static GitHubViewTrafficBuilder builder(final GitHubViewTraffic from) {
        return new GitHubViewTrafficBuilder()
                .count(from.count())
                .uniques(from.uniques())
                .views(from.views());
    }

    public GitHubViewTrafficBuilder count(final int count) {
        this.count = count;
        return this;
    }

    public GitHubViewTrafficBuilder uniques(final int uniques) {
        this.uniques = uniques;
        return this;
    }

    public GitHubViewTrafficBuilder views(final List<GitHubTraffic> views) {
        this.views = views;
        return this;
    }

    public GitHubViewTraffic build() {
        return new GitHubViewTraffic(count, uniques, views);
    }
}
