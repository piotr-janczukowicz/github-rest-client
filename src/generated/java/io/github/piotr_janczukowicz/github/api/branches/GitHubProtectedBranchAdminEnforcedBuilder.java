package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProtectedBranchAdminEnforcedBuilder {

    private String url;
    private boolean enabled;

    private GitHubProtectedBranchAdminEnforcedBuilder() {}

    public static GitHubProtectedBranchAdminEnforcedBuilder builder() {
        return new GitHubProtectedBranchAdminEnforcedBuilder();
    }

    public static GitHubProtectedBranchAdminEnforcedBuilder builder(final GitHubProtectedBranchAdminEnforced from) {
        return new GitHubProtectedBranchAdminEnforcedBuilder()
                .url(from.url())
                .enabled(from.enabled());
    }

    public GitHubProtectedBranchAdminEnforcedBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchAdminEnforcedBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubProtectedBranchAdminEnforced build() {
        return new GitHubProtectedBranchAdminEnforced(url, enabled);
    }
}
