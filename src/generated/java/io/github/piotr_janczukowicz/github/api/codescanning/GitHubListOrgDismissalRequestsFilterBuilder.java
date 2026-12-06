package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalRequestStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalTimePeriod;

@Generated
public final class GitHubListOrgDismissalRequestsFilterBuilder {

    private String reviewer;
    private String requester;
    private GitHubAlertDismissalTimePeriod timePeriod;
    private GitHubAlertDismissalRequestStatus requestStatus;
    private String repositoryName;

    private GitHubListOrgDismissalRequestsFilterBuilder() {}

    public static GitHubListOrgDismissalRequestsFilterBuilder builder() {
        return new GitHubListOrgDismissalRequestsFilterBuilder();
    }

    public static GitHubListOrgDismissalRequestsFilterBuilder builder(final GitHubListOrgDismissalRequestsFilter from) {
        return new GitHubListOrgDismissalRequestsFilterBuilder()
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus())
                .repositoryName(from.repositoryName());
    }

    public GitHubListOrgDismissalRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilterBuilder timePeriod(final GitHubAlertDismissalTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilterBuilder requestStatus(final GitHubAlertDismissalRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilterBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubListOrgDismissalRequestsFilter build() {
        return new GitHubListOrgDismissalRequestsFilter(reviewer, requester, timePeriod, requestStatus, repositoryName);
    }
}
