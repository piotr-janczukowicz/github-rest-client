package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListRepoPushBypassRequestsFilterBuilder {

    private String reviewer;
    private String requester;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private GitHubBypassRequestStatus requestStatus;

    private GitHubListRepoPushBypassRequestsFilterBuilder() {}

    public static GitHubListRepoPushBypassRequestsFilterBuilder builder() {
        return new GitHubListRepoPushBypassRequestsFilterBuilder();
    }

    public static GitHubListRepoPushBypassRequestsFilterBuilder builder(final GitHubListRepoPushBypassRequestsFilter from) {
        return new GitHubListRepoPushBypassRequestsFilterBuilder()
                .reviewer(from.reviewer())
                .requester(from.requester())
                .timePeriod(from.timePeriod())
                .requestStatus(from.requestStatus());
    }

    public GitHubListRepoPushBypassRequestsFilterBuilder reviewer(final String reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubListRepoPushBypassRequestsFilterBuilder requester(final String requester) {
        this.requester = requester;
        return this;
    }

    public GitHubListRepoPushBypassRequestsFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListRepoPushBypassRequestsFilterBuilder requestStatus(final GitHubBypassRequestStatus requestStatus) {
        this.requestStatus = requestStatus;
        return this;
    }

    public GitHubListRepoPushBypassRequestsFilter build() {
        return new GitHubListRepoPushBypassRequestsFilter(reviewer, requester, timePeriod, requestStatus);
    }
}
