package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageRunConfigApplyPayloadBuilder {

    private String runId;

    private GitHubManageRunConfigApplyPayloadBuilder() {}

    public static GitHubManageRunConfigApplyPayloadBuilder builder() {
        return new GitHubManageRunConfigApplyPayloadBuilder();
    }

    public static GitHubManageRunConfigApplyPayloadBuilder builder(final GitHubManageRunConfigApplyPayload from) {
        return new GitHubManageRunConfigApplyPayloadBuilder()
                .runId(from.runId());
    }

    public GitHubManageRunConfigApplyPayloadBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitHubManageRunConfigApplyPayload build() {
        return new GitHubManageRunConfigApplyPayload(runId);
    }
}
