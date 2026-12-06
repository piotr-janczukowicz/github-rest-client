package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListCheckRunsForRefFilterBuilder {

    private String checkName;
    private GitHubCheckRunQueryStatus status;
    private GitHubCheckRunFilterMode filter;
    private Long appId;

    private GitHubListCheckRunsForRefFilterBuilder() {}

    public static GitHubListCheckRunsForRefFilterBuilder builder() {
        return new GitHubListCheckRunsForRefFilterBuilder();
    }

    public static GitHubListCheckRunsForRefFilterBuilder builder(final GitHubListCheckRunsForRefFilter from) {
        return new GitHubListCheckRunsForRefFilterBuilder()
                .checkName(from.checkName())
                .status(from.status())
                .filter(from.filter())
                .appId(from.appId());
    }

    public GitHubListCheckRunsForRefFilterBuilder checkName(final String checkName) {
        this.checkName = checkName;
        return this;
    }

    public GitHubListCheckRunsForRefFilterBuilder status(final GitHubCheckRunQueryStatus status) {
        this.status = status;
        return this;
    }

    public GitHubListCheckRunsForRefFilterBuilder filter(final GitHubCheckRunFilterMode filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListCheckRunsForRefFilterBuilder appId(final Long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubListCheckRunsForRefFilter build() {
        return new GitHubListCheckRunsForRefFilter(checkName, status, filter, appId);
    }
}
