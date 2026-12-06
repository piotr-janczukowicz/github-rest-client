package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListOrgDismissalRequestsFilterBuilder {

    private String repositoryName;
    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubListOrgDismissalRequestStatus requestStatus;

    private GitHubListOrgDismissalRequestsFilterBuilder() {}

    public static GitHubListOrgDismissalRequestsFilterBuilder builder() {
        return new GitHubListOrgDismissalRequestsFilterBuilder();
    }

    public static GitHubListOrgDismissalRequestsFilterBuilder builder(final GitHubListOrgDismissalRequestsFilter from) {
        return new GitHubListOrgDismissalRequestsFilterBuilder()
                .repositoryName(from.repositoryName())
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListOrgDismissalRequestsFilterBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilterBuilder requestStatus(final GitHubListOrgDismissalRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilter build() {
        return new GitHubListOrgDismissalRequestsFilter(repositoryName, reviewer, requester, timePeriod, requestStatus);
    }
}
