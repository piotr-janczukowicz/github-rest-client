package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingCostCenterMembershipResourceBuilder {

    private GitHubBillingCostCenterMembershipResourceType type;
    private GitHubBillingCostCenterMembershipResourceIdentifier identifier;

    private GitHubBillingCostCenterMembershipResourceBuilder() {}

    public static GitHubBillingCostCenterMembershipResourceBuilder builder() {
        return new GitHubBillingCostCenterMembershipResourceBuilder();
    }

    public static GitHubBillingCostCenterMembershipResourceBuilder builder(final GitHubBillingCostCenterMembershipResource from) {
        return new GitHubBillingCostCenterMembershipResourceBuilder()
                .type(from.type())
                .identifier(from.identifier());
    }

    public GitHubBillingCostCenterMembershipResourceBuilder type(final GitHubBillingCostCenterMembershipResourceType type) {
        this.type = type;
        return this;
    }

    public GitHubBillingCostCenterMembershipResourceBuilder identifier(final GitHubBillingCostCenterMembershipResourceIdentifier identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitHubBillingCostCenterMembershipResource build() {
        return new GitHubBillingCostCenterMembershipResource(type, identifier);
    }
}
