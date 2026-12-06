package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateBranchProtectionRequiredStatusCheckBuilder {

    private String context;
    private Long appId;

    private GitHubUpdateBranchProtectionRequiredStatusCheckBuilder() {}

    public static GitHubUpdateBranchProtectionRequiredStatusCheckBuilder builder() {
        return new GitHubUpdateBranchProtectionRequiredStatusCheckBuilder();
    }

    public static GitHubUpdateBranchProtectionRequiredStatusCheckBuilder builder(final GitHubUpdateBranchProtectionRequiredStatusCheck from) {
        return new GitHubUpdateBranchProtectionRequiredStatusCheckBuilder()
                .context(from.context())
                .appId(from.appId());
    }

    public GitHubUpdateBranchProtectionRequiredStatusCheckBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredStatusCheckBuilder appId(final Long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredStatusCheck build() {
        return new GitHubUpdateBranchProtectionRequiredStatusCheck(context, appId);
    }
}
