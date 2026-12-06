package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListDismissalRequestsForOrgFilterBuilder {

    private String repositoryName;
    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubDismissalRequestStatus requestStatus;

    private GitHubListDismissalRequestsForOrgFilterBuilder() {}

    public static GitHubListDismissalRequestsForOrgFilterBuilder builder() {
        return new GitHubListDismissalRequestsForOrgFilterBuilder();
    }

    public static GitHubListDismissalRequestsForOrgFilterBuilder builder(final GitHubListDismissalRequestsForOrgFilter from) {
        return new GitHubListDismissalRequestsForOrgFilterBuilder()
                .repositoryName(from.repositoryName())
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListDismissalRequestsForOrgFilterBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubListDismissalRequestsForOrgFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListDismissalRequestsForOrgFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListDismissalRequestsForOrgFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListDismissalRequestsForOrgFilterBuilder requestStatus(final GitHubDismissalRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListDismissalRequestsForOrgFilter build() {
        return new GitHubListDismissalRequestsForOrgFilter(repositoryName, reviewer, requester, timePeriod, requestStatus);
    }
}
