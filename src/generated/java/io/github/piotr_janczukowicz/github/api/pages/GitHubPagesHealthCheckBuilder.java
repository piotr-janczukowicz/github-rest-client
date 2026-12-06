package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPagesHealthCheckBuilder {

    private GitHubPagesHealthCheckDomain domain;
    private GitHubPagesHealthCheckDomain altDomain;

    private GitHubPagesHealthCheckBuilder() {}

    public static GitHubPagesHealthCheckBuilder builder() {
        return new GitHubPagesHealthCheckBuilder();
    }

    public static GitHubPagesHealthCheckBuilder builder(final GitHubPagesHealthCheck from) {
        return new GitHubPagesHealthCheckBuilder()
                .domain(from.domain())
                .altDomain(from.altDomain());
    }

    public GitHubPagesHealthCheckBuilder domain(final GitHubPagesHealthCheckDomain domain) {
        this.domain = domain;
        return this;
    }

    public GitHubPagesHealthCheckBuilder altDomain(final GitHubPagesHealthCheckDomain altDomain) {
        this.altDomain = altDomain;
        return this;
    }

    public GitHubPagesHealthCheck build() {
        return new GitHubPagesHealthCheck(domain, altDomain);
    }
}
