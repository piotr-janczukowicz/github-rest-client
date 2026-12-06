package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsPoliciesForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubActionsPolicy> policies;

    private GitHubActionsPoliciesForEnterpriseBuilder() {}

    public static GitHubActionsPoliciesForEnterpriseBuilder builder() {
        return new GitHubActionsPoliciesForEnterpriseBuilder();
    }

    public static GitHubActionsPoliciesForEnterpriseBuilder builder(final GitHubActionsPoliciesForEnterprise from) {
        return new GitHubActionsPoliciesForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .policies(from.policies());
    }

    public GitHubActionsPoliciesForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsPoliciesForEnterpriseBuilder policies(final List<GitHubActionsPolicy> policies) {
        this.policies = policies;
        return this;
    }

    public GitHubActionsPoliciesForEnterprise build() {
        return new GitHubActionsPoliciesForEnterprise(totalCount, policies);
    }
}
