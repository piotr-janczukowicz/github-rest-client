package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageRunConfigApplyResultBuilder {

    private String runId;

    private GitHubManageRunConfigApplyResultBuilder() {}

    public static GitHubManageRunConfigApplyResultBuilder builder() {
        return new GitHubManageRunConfigApplyResultBuilder();
    }

    public static GitHubManageRunConfigApplyResultBuilder builder(final GitHubManageRunConfigApplyResult from) {
        return new GitHubManageRunConfigApplyResultBuilder()
                .runId(from.runId());
    }

    public GitHubManageRunConfigApplyResultBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitHubManageRunConfigApplyResult build() {
        return new GitHubManageRunConfigApplyResult(runId);
    }
}
