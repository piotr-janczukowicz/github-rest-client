package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingCostCenterMembershipResourceIdentifierBuilder {

    private String login;
    private String name;
    private String owner;
    private String slug;

    private GitHubBillingCostCenterMembershipResourceIdentifierBuilder() {}

    public static GitHubBillingCostCenterMembershipResourceIdentifierBuilder builder() {
        return new GitHubBillingCostCenterMembershipResourceIdentifierBuilder();
    }

    public static GitHubBillingCostCenterMembershipResourceIdentifierBuilder builder(final GitHubBillingCostCenterMembershipResourceIdentifier from) {
        return new GitHubBillingCostCenterMembershipResourceIdentifierBuilder()
                .login(from.login())
                .name(from.name())
                .owner(from.owner())
                .slug(from.slug());
    }

    public GitHubBillingCostCenterMembershipResourceIdentifierBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubBillingCostCenterMembershipResourceIdentifierBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBillingCostCenterMembershipResourceIdentifierBuilder owner(final String owner) {
        this.owner = owner;
        return this;
    }

    public GitHubBillingCostCenterMembershipResourceIdentifierBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubBillingCostCenterMembershipResourceIdentifier build() {
        return new GitHubBillingCostCenterMembershipResourceIdentifier(login, name, owner, slug);
    }
}
