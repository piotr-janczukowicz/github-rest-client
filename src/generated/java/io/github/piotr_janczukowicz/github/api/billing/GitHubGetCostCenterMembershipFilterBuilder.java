package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetCostCenterMembershipFilterBuilder {

    private GitHubGetCostCenterMembershipResourceType resourceType;
    private String name;

    private GitHubGetCostCenterMembershipFilterBuilder() {}

    public static GitHubGetCostCenterMembershipFilterBuilder builder() {
        return new GitHubGetCostCenterMembershipFilterBuilder();
    }

    public static GitHubGetCostCenterMembershipFilterBuilder builder(final GitHubGetCostCenterMembershipFilter from) {
        return new GitHubGetCostCenterMembershipFilterBuilder()
                .resourceType(from.resourceType())
                .name(from.name());
    }

    public GitHubGetCostCenterMembershipFilterBuilder resourceType(final GitHubGetCostCenterMembershipResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitHubGetCostCenterMembershipFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetCostCenterMembershipFilter build() {
        return new GitHubGetCostCenterMembershipFilter(resourceType, name);
    }
}
