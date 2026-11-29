package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubBranchesApi {

    private final LazyValue<GitHubBranchApi> branch;
    private final LazyValue<GitHubBranchesBranchProtectionApi> branchProtection;

    public GitHubBranchesApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.branch = new LazyValue<>(() -> new GitHubBranchApi(caller));
        this.branchProtection = new LazyValue<>(() -> new GitHubBranchesBranchProtectionApi(caller));
    }

    public GitHubBranchApi branch() {
        return branch.get();
    }

    public GitHubBranchesBranchProtectionApi branchProtection() {
        return branchProtection.get();
    }
}
