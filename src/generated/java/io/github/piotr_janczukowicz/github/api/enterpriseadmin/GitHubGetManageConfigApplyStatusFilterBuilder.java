package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetManageConfigApplyStatusFilterBuilder {

    private String runId;

    private GitHubGetManageConfigApplyStatusFilterBuilder() {}

    public static GitHubGetManageConfigApplyStatusFilterBuilder builder() {
        return new GitHubGetManageConfigApplyStatusFilterBuilder();
    }

    public static GitHubGetManageConfigApplyStatusFilterBuilder builder(final GitHubGetManageConfigApplyStatusFilter from) {
        return new GitHubGetManageConfigApplyStatusFilterBuilder()
                .runId(from.runId());
    }

    public GitHubGetManageConfigApplyStatusFilterBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitHubGetManageConfigApplyStatusFilter build() {
        return new GitHubGetManageConfigApplyStatusFilter(runId);
    }
}
