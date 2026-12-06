package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingCostCenterMembershipMembershipCostCenterBuilder {

    private String id;
    private String name;

    private GitHubBillingCostCenterMembershipMembershipCostCenterBuilder() {}

    public static GitHubBillingCostCenterMembershipMembershipCostCenterBuilder builder() {
        return new GitHubBillingCostCenterMembershipMembershipCostCenterBuilder();
    }

    public static GitHubBillingCostCenterMembershipMembershipCostCenterBuilder builder(final GitHubBillingCostCenterMembershipMembershipCostCenter from) {
        return new GitHubBillingCostCenterMembershipMembershipCostCenterBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubBillingCostCenterMembershipMembershipCostCenterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubBillingCostCenterMembershipMembershipCostCenterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBillingCostCenterMembershipMembershipCostCenter build() {
        return new GitHubBillingCostCenterMembershipMembershipCostCenter(id, name);
    }
}
