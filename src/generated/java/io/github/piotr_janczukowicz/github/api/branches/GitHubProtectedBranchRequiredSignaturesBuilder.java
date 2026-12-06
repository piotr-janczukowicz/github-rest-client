package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProtectedBranchRequiredSignaturesBuilder {

    private String url;
    private boolean enabled;

    private GitHubProtectedBranchRequiredSignaturesBuilder() {}

    public static GitHubProtectedBranchRequiredSignaturesBuilder builder() {
        return new GitHubProtectedBranchRequiredSignaturesBuilder();
    }

    public static GitHubProtectedBranchRequiredSignaturesBuilder builder(final GitHubProtectedBranchRequiredSignatures from) {
        return new GitHubProtectedBranchRequiredSignaturesBuilder()
                .url(from.url())
                .enabled(from.enabled());
    }

    public GitHubProtectedBranchRequiredSignaturesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchRequiredSignaturesBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubProtectedBranchRequiredSignatures build() {
        return new GitHubProtectedBranchRequiredSignatures(url, enabled);
    }
}
