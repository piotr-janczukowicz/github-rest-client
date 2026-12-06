package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsPoliciesBuilder {

    private int totalCount;
    private List<GitHubActionsPolicy> policies;

    private GitHubActionsPoliciesBuilder() {}

    public static GitHubActionsPoliciesBuilder builder() {
        return new GitHubActionsPoliciesBuilder();
    }

    public static GitHubActionsPoliciesBuilder builder(final GitHubActionsPolicies from) {
        return new GitHubActionsPoliciesBuilder()
                .totalCount(from.totalCount())
                .policies(from.policies());
    }

    public GitHubActionsPoliciesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsPoliciesBuilder policies(final List<GitHubActionsPolicy> policies) {
        this.policies = policies;
        return this;
    }

    public GitHubActionsPolicies build() {
        return new GitHubActionsPolicies(totalCount, policies);
    }
}
