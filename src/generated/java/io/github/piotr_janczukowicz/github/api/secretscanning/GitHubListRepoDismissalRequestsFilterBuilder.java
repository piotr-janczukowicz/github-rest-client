package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListRepoDismissalRequestsFilterBuilder {

    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubListRepoDismissalRequestStatus requestStatus;

    private GitHubListRepoDismissalRequestsFilterBuilder() {}

    public static GitHubListRepoDismissalRequestsFilterBuilder builder() {
        return new GitHubListRepoDismissalRequestsFilterBuilder();
    }

    public static GitHubListRepoDismissalRequestsFilterBuilder builder(final GitHubListRepoDismissalRequestsFilter from) {
        return new GitHubListRepoDismissalRequestsFilterBuilder()
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListRepoDismissalRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListRepoDismissalRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListRepoDismissalRequestsFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListRepoDismissalRequestsFilterBuilder requestStatus(final GitHubListRepoDismissalRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListRepoDismissalRequestsFilter build() {
        return new GitHubListRepoDismissalRequestsFilter(reviewer, requester, timePeriod, requestStatus);
    }
}
