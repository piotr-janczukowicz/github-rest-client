package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListEnterpriseTokenInventoryFilterBuilder {

    private String tokenTypes;
    private GitHubListEnterpriseTokenInventoryAuthorizationState authorizationState;
    private String owner;
    private String organization;
    private String application;

    private GitHubListEnterpriseTokenInventoryFilterBuilder() {}

    public static GitHubListEnterpriseTokenInventoryFilterBuilder builder() {
        return new GitHubListEnterpriseTokenInventoryFilterBuilder();
    }

    public static GitHubListEnterpriseTokenInventoryFilterBuilder builder(final GitHubListEnterpriseTokenInventoryFilter from) {
        return new GitHubListEnterpriseTokenInventoryFilterBuilder()
                .tokenTypes(from.tokenTypes())
                .authorizationState(from.authorizationState())
                .owner(from.owner())
                .organization(from.organization())
                .application(from.application());
    }

    public GitHubListEnterpriseTokenInventoryFilterBuilder tokenTypes(final String tokenTypes) {
        this.tokenTypes = tokenTypes;
        return this;
    }

    public GitHubListEnterpriseTokenInventoryFilterBuilder authorizationState(final GitHubListEnterpriseTokenInventoryAuthorizationState authorizationState) {
        this.authorizationState = authorizationState;
        return this;
    }

    public GitHubListEnterpriseTokenInventoryFilterBuilder owner(final String owner) {
        this.owner = owner;
        return this;
    }

    public GitHubListEnterpriseTokenInventoryFilterBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubListEnterpriseTokenInventoryFilterBuilder application(final String application) {
        this.application = application;
        return this;
    }

    public GitHubListEnterpriseTokenInventoryFilter build() {
        return new GitHubListEnterpriseTokenInventoryFilter(tokenTypes, authorizationState, owner, organization, application);
    }
}
