package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProtectedBranchEnforceAdminsBuilder {

    private String url;
    private boolean enabled;

    private GitHubProtectedBranchEnforceAdminsBuilder() {}

    public static GitHubProtectedBranchEnforceAdminsBuilder builder() {
        return new GitHubProtectedBranchEnforceAdminsBuilder();
    }

    public static GitHubProtectedBranchEnforceAdminsBuilder builder(final GitHubProtectedBranchEnforceAdmins from) {
        return new GitHubProtectedBranchEnforceAdminsBuilder()
                .url(from.url())
                .enabled(from.enabled());
    }

    public GitHubProtectedBranchEnforceAdminsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchEnforceAdminsBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubProtectedBranchEnforceAdmins build() {
        return new GitHubProtectedBranchEnforceAdmins(url, enabled);
    }
}
