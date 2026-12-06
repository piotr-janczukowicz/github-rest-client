package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListPushBypassRequestsFilterBuilder {

    private String organizationName;
    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubBypassRequestStatus requestStatus;

    private GitHubListPushBypassRequestsFilterBuilder() {}

    public static GitHubListPushBypassRequestsFilterBuilder builder() {
        return new GitHubListPushBypassRequestsFilterBuilder();
    }

    public static GitHubListPushBypassRequestsFilterBuilder builder(final GitHubListPushBypassRequestsFilter from) {
        return new GitHubListPushBypassRequestsFilterBuilder()
                .organizationName(from.organizationName())
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListPushBypassRequestsFilterBuilder organizationName(final String organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubListPushBypassRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListPushBypassRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListPushBypassRequestsFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListPushBypassRequestsFilterBuilder requestStatus(final GitHubBypassRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListPushBypassRequestsFilter build() {
        return new GitHubListPushBypassRequestsFilter(organizationName, reviewer, requester, timePeriod, requestStatus);
    }
}
