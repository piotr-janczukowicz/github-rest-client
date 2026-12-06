package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListOrgBypassRequestsFilterBuilder {

    private String repositoryName;
    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubListOrgBypassRequestStatus requestStatus;

    private GitHubListOrgBypassRequestsFilterBuilder() {}

    public static GitHubListOrgBypassRequestsFilterBuilder builder() {
        return new GitHubListOrgBypassRequestsFilterBuilder();
    }

    public static GitHubListOrgBypassRequestsFilterBuilder builder(final GitHubListOrgBypassRequestsFilter from) {
        return new GitHubListOrgBypassRequestsFilterBuilder()
                .repositoryName(from.repositoryName())
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListOrgBypassRequestsFilterBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubListOrgBypassRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListOrgBypassRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListOrgBypassRequestsFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListOrgBypassRequestsFilterBuilder requestStatus(final GitHubListOrgBypassRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListOrgBypassRequestsFilter build() {
        return new GitHubListOrgBypassRequestsFilter(repositoryName, reviewer, requester, timePeriod, requestStatus);
    }
}
