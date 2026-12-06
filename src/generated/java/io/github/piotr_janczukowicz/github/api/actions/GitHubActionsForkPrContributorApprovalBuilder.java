package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsForkPrContributorApprovalBuilder {

    private GitHubForkPrContributorApprovalPolicy approvalPolicy;

    private GitHubActionsForkPrContributorApprovalBuilder() {}

    public static GitHubActionsForkPrContributorApprovalBuilder builder() {
        return new GitHubActionsForkPrContributorApprovalBuilder();
    }

    public static GitHubActionsForkPrContributorApprovalBuilder builder(final GitHubActionsForkPrContributorApproval from) {
        return new GitHubActionsForkPrContributorApprovalBuilder()
                .approvalPolicy(from.approvalPolicy());
    }

    public GitHubActionsForkPrContributorApprovalBuilder approvalPolicy(final GitHubForkPrContributorApprovalPolicy approvalPolicy) {
        this.approvalPolicy = approvalPolicy;
        return this;
    }

    public GitHubActionsForkPrContributorApproval build() {
        return new GitHubActionsForkPrContributorApproval(approvalPolicy);
    }
}
