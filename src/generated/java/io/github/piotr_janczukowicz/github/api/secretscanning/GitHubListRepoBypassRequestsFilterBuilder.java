package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListRepoBypassRequestsFilterBuilder {

    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubListRepoBypassRequestStatus requestStatus;

    private GitHubListRepoBypassRequestsFilterBuilder() {}

    public static GitHubListRepoBypassRequestsFilterBuilder builder() {
        return new GitHubListRepoBypassRequestsFilterBuilder();
    }

    public static GitHubListRepoBypassRequestsFilterBuilder builder(final GitHubListRepoBypassRequestsFilter from) {
        return new GitHubListRepoBypassRequestsFilterBuilder()
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListRepoBypassRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListRepoBypassRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListRepoBypassRequestsFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListRepoBypassRequestsFilterBuilder requestStatus(final GitHubListRepoBypassRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListRepoBypassRequestsFilter build() {
        return new GitHubListRepoBypassRequestsFilter(reviewer, requester, timePeriod, requestStatus);
    }
}
