package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder {

    private Boolean includeEnterpriseSlug;

    private GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder() {}

    public static GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder builder() {
        return new GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder();
    }

    public static GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder builder(final GitHubActionsOidcCustomIssuerPolicyForEnterprise from) {
        return new GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder()
                .includeEnterpriseSlug(from.includeEnterpriseSlug());
    }

    public GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder includeEnterpriseSlug(final Boolean includeEnterpriseSlug) {
        this.includeEnterpriseSlug = includeEnterpriseSlug;
        return this;
    }

    public GitHubActionsOidcCustomIssuerPolicyForEnterprise build() {
        return new GitHubActionsOidcCustomIssuerPolicyForEnterprise(includeEnterpriseSlug);
    }
}
