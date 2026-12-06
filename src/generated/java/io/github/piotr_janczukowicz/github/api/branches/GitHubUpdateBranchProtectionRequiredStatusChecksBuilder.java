package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateBranchProtectionRequiredStatusChecksBuilder {

    private boolean strict;
    private List<String> contexts;
    private List<GitHubUpdateBranchProtectionRequiredStatusCheck> checks;

    private GitHubUpdateBranchProtectionRequiredStatusChecksBuilder() {}

    public static GitHubUpdateBranchProtectionRequiredStatusChecksBuilder builder() {
        return new GitHubUpdateBranchProtectionRequiredStatusChecksBuilder();
    }

    public static GitHubUpdateBranchProtectionRequiredStatusChecksBuilder builder(final GitHubUpdateBranchProtectionRequiredStatusChecks from) {
        return new GitHubUpdateBranchProtectionRequiredStatusChecksBuilder()
                .strict(from.strict())
                .contexts(from.contexts())
                .checks(from.checks());
    }

    public GitHubUpdateBranchProtectionRequiredStatusChecksBuilder strict(final boolean strict) {
        this.strict = strict;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredStatusChecksBuilder contexts(final List<String> contexts) {
        this.contexts = contexts;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredStatusChecksBuilder checks(final List<GitHubUpdateBranchProtectionRequiredStatusCheck> checks) {
        this.checks = checks;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredStatusChecks build() {
        return new GitHubUpdateBranchProtectionRequiredStatusChecks(strict, contexts, checks);
    }
}
