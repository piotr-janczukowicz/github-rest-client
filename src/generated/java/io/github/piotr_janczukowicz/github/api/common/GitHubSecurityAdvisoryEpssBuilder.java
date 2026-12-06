package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecurityAdvisoryEpssBuilder {

    private Double percentage;
    private Double percentile;

    private GitHubSecurityAdvisoryEpssBuilder() {}

    public static GitHubSecurityAdvisoryEpssBuilder builder() {
        return new GitHubSecurityAdvisoryEpssBuilder();
    }

    public static GitHubSecurityAdvisoryEpssBuilder builder(final GitHubSecurityAdvisoryEpss from) {
        return new GitHubSecurityAdvisoryEpssBuilder()
                .percentage(from.percentage())
                .percentile(from.percentile());
    }

    public GitHubSecurityAdvisoryEpssBuilder percentage(final Double percentage) {
        this.percentage = percentage;
        return this;
    }

    public GitHubSecurityAdvisoryEpssBuilder percentile(final Double percentile) {
        this.percentile = percentile;
        return this;
    }

    public GitHubSecurityAdvisoryEpss build() {
        return new GitHubSecurityAdvisoryEpss(percentage, percentile);
    }
}
