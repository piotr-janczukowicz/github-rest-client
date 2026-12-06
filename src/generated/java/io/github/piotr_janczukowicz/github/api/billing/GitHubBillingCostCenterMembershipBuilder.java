package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingCostCenterMembershipBuilder {

    private GitHubBillingCostCenterMembershipResource resource;
    private List<GitHubBillingCostCenterMembershipMembership> memberships;

    private GitHubBillingCostCenterMembershipBuilder() {}

    public static GitHubBillingCostCenterMembershipBuilder builder() {
        return new GitHubBillingCostCenterMembershipBuilder();
    }

    public static GitHubBillingCostCenterMembershipBuilder builder(final GitHubBillingCostCenterMembership from) {
        return new GitHubBillingCostCenterMembershipBuilder()
                .resource(from.resource())
                .memberships(from.memberships());
    }

    public GitHubBillingCostCenterMembershipBuilder resource(final GitHubBillingCostCenterMembershipResource resource) {
        this.resource = resource;
        return this;
    }

    public GitHubBillingCostCenterMembershipBuilder memberships(final List<GitHubBillingCostCenterMembershipMembership> memberships) {
        this.memberships = memberships;
        return this;
    }

    public GitHubBillingCostCenterMembership build() {
        return new GitHubBillingCostCenterMembership(resource, memberships);
    }
}
