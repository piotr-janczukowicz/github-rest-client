package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingCostCenterMembershipMembershipBuilder {

    private GitHubBillingCostCenterMembershipMembershipCostCenter costCenter;

    private GitHubBillingCostCenterMembershipMembershipBuilder() {}

    public static GitHubBillingCostCenterMembershipMembershipBuilder builder() {
        return new GitHubBillingCostCenterMembershipMembershipBuilder();
    }

    public static GitHubBillingCostCenterMembershipMembershipBuilder builder(final GitHubBillingCostCenterMembershipMembership from) {
        return new GitHubBillingCostCenterMembershipMembershipBuilder()
                .costCenter(from.costCenter());
    }

    public GitHubBillingCostCenterMembershipMembershipBuilder costCenter(final GitHubBillingCostCenterMembershipMembershipCostCenter costCenter) {
        this.costCenter = costCenter;
        return this;
    }

    public GitHubBillingCostCenterMembershipMembership build() {
        return new GitHubBillingCostCenterMembershipMembership(costCenter);
    }
}
