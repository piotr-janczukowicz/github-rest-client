package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetManageConfigApplyEventsFilterBuilder {

    private String lastRequestId;

    private GitHubGetManageConfigApplyEventsFilterBuilder() {}

    public static GitHubGetManageConfigApplyEventsFilterBuilder builder() {
        return new GitHubGetManageConfigApplyEventsFilterBuilder();
    }

    public static GitHubGetManageConfigApplyEventsFilterBuilder builder(final GitHubGetManageConfigApplyEventsFilter from) {
        return new GitHubGetManageConfigApplyEventsFilterBuilder()
                .lastRequestId(from.lastRequestId());
    }

    public GitHubGetManageConfigApplyEventsFilterBuilder lastRequestId(final String lastRequestId) {
        this.lastRequestId = lastRequestId;
        return this;
    }

    public GitHubGetManageConfigApplyEventsFilter build() {
        return new GitHubGetManageConfigApplyEventsFilter(lastRequestId);
    }
}
