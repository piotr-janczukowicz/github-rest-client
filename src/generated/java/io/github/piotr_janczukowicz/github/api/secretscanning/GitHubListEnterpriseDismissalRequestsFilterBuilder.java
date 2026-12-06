package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListEnterpriseDismissalRequestsFilterBuilder {

    private String organizationName;
    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubListEnterpriseDismissalRequestStatus requestStatus;

    private GitHubListEnterpriseDismissalRequestsFilterBuilder() {}

    public static GitHubListEnterpriseDismissalRequestsFilterBuilder builder() {
        return new GitHubListEnterpriseDismissalRequestsFilterBuilder();
    }

    public static GitHubListEnterpriseDismissalRequestsFilterBuilder builder(final GitHubListEnterpriseDismissalRequestsFilter from) {
        return new GitHubListEnterpriseDismissalRequestsFilterBuilder()
                .organizationName(from.organizationName())
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListEnterpriseDismissalRequestsFilterBuilder organizationName(final String organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubListEnterpriseDismissalRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListEnterpriseDismissalRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListEnterpriseDismissalRequestsFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListEnterpriseDismissalRequestsFilterBuilder requestStatus(final GitHubListEnterpriseDismissalRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListEnterpriseDismissalRequestsFilter build() {
        return new GitHubListEnterpriseDismissalRequestsFilter(organizationName, reviewer, requester, timePeriod, requestStatus);
    }
}
