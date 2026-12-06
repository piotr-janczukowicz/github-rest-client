package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListEnterpriseBypassRequestsFilterBuilder {

    private String organizationName;
    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubListEnterpriseBypassRequestStatus requestStatus;

    private GitHubListEnterpriseBypassRequestsFilterBuilder() {}

    public static GitHubListEnterpriseBypassRequestsFilterBuilder builder() {
        return new GitHubListEnterpriseBypassRequestsFilterBuilder();
    }

    public static GitHubListEnterpriseBypassRequestsFilterBuilder builder(final GitHubListEnterpriseBypassRequestsFilter from) {
        return new GitHubListEnterpriseBypassRequestsFilterBuilder()
                .organizationName(from.organizationName())
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListEnterpriseBypassRequestsFilterBuilder organizationName(final String organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubListEnterpriseBypassRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListEnterpriseBypassRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListEnterpriseBypassRequestsFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListEnterpriseBypassRequestsFilterBuilder requestStatus(final GitHubListEnterpriseBypassRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListEnterpriseBypassRequestsFilter build() {
        return new GitHubListEnterpriseBypassRequestsFilter(organizationName, reviewer, requester, timePeriod, requestStatus);
    }
}
