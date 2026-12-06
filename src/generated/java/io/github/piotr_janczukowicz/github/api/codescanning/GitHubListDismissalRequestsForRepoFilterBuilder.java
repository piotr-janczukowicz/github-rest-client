package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalRequestStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalTimePeriod;

@Generated
public final class GitHubListDismissalRequestsForRepoFilterBuilder {

    private String reviewer;
    private String requester;
    private GitHubAlertDismissalTimePeriod timePeriod;
    private GitHubAlertDismissalRequestStatus requestStatus;

    private GitHubListDismissalRequestsForRepoFilterBuilder() {}

    public static GitHubListDismissalRequestsForRepoFilterBuilder builder() {
        return new GitHubListDismissalRequestsForRepoFilterBuilder();
    }

    public static GitHubListDismissalRequestsForRepoFilterBuilder builder(final GitHubListDismissalRequestsForRepoFilter from) {
        return new GitHubListDismissalRequestsForRepoFilterBuilder()
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListDismissalRequestsForRepoFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListDismissalRequestsForRepoFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListDismissalRequestsForRepoFilterBuilder timePeriod(final GitHubAlertDismissalTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListDismissalRequestsForRepoFilterBuilder requestStatus(final GitHubAlertDismissalRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListDismissalRequestsForRepoFilter build() {
        return new GitHubListDismissalRequestsForRepoFilter(reviewer, requester, timePeriod, requestStatus);
    }
}
