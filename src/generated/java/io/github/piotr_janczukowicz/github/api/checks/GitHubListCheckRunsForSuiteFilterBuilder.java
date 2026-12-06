package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListCheckRunsForSuiteFilterBuilder {

    private String checkName;
    private GitHubCheckRunQueryStatus status;
    private GitHubCheckRunFilterMode filter;

    private GitHubListCheckRunsForSuiteFilterBuilder() {}

    public static GitHubListCheckRunsForSuiteFilterBuilder builder() {
        return new GitHubListCheckRunsForSuiteFilterBuilder();
    }

    public static GitHubListCheckRunsForSuiteFilterBuilder builder(final GitHubListCheckRunsForSuiteFilter from) {
        return new GitHubListCheckRunsForSuiteFilterBuilder()
                .checkName(from.checkName())
                .status(from.status())
                .filter(from.filter());
    }

    public GitHubListCheckRunsForSuiteFilterBuilder checkName(final String checkName) {
        this.checkName = checkName;
        return this;
    }

    public GitHubListCheckRunsForSuiteFilterBuilder status(final GitHubCheckRunQueryStatus status) {
        this.status = status;
        return this;
    }

    public GitHubListCheckRunsForSuiteFilterBuilder filter(final GitHubCheckRunFilterMode filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListCheckRunsForSuiteFilter build() {
        return new GitHubListCheckRunsForSuiteFilter(checkName, status, filter);
    }
}
