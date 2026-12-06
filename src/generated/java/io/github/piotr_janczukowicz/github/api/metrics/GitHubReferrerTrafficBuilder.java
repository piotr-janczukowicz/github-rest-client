package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReferrerTrafficBuilder {

    private String referrer;
    private int count;
    private int uniques;

    private GitHubReferrerTrafficBuilder() {}

    public static GitHubReferrerTrafficBuilder builder() {
        return new GitHubReferrerTrafficBuilder();
    }

    public static GitHubReferrerTrafficBuilder builder(final GitHubReferrerTraffic from) {
        return new GitHubReferrerTrafficBuilder()
                .referrer(from.referrer())
                .count(from.count())
                .uniques(from.uniques());
    }

    public GitHubReferrerTrafficBuilder referrer(final String referrer) {
        this.referrer = referrer;
        return this;
    }

    public GitHubReferrerTrafficBuilder count(final int count) {
        this.count = count;
        return this;
    }

    public GitHubReferrerTrafficBuilder uniques(final int uniques) {
        this.uniques = uniques;
        return this;
    }

    public GitHubReferrerTraffic build() {
        return new GitHubReferrerTraffic(referrer, count, uniques);
    }
}
