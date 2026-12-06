package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckRunCheckSuiteBuilder {

    private long id;

    private GitHubCheckRunCheckSuiteBuilder() {}

    public static GitHubCheckRunCheckSuiteBuilder builder() {
        return new GitHubCheckRunCheckSuiteBuilder();
    }

    public static GitHubCheckRunCheckSuiteBuilder builder(final GitHubCheckRunCheckSuite from) {
        return new GitHubCheckRunCheckSuiteBuilder()
                .id(from.id());
    }

    public GitHubCheckRunCheckSuiteBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCheckRunCheckSuite build() {
        return new GitHubCheckRunCheckSuite(id);
    }
}
