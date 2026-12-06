package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder {

    private GitHubGetAdvancedSecurityBillingOrgProduct advancedSecurityProduct;

    private GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder() {}

    public static GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder builder() {
        return new GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder();
    }

    public static GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder builder(final GitHubGetGithubAdvancedSecurityBillingOrgFilter from) {
        return new GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder()
                .advancedSecurityProduct(from.advancedSecurityProduct());
    }

    public GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder advancedSecurityProduct(final GitHubGetAdvancedSecurityBillingOrgProduct advancedSecurityProduct) {
        this.advancedSecurityProduct = advancedSecurityProduct;
        return this;
    }

    public GitHubGetGithubAdvancedSecurityBillingOrgFilter build() {
        return new GitHubGetGithubAdvancedSecurityBillingOrgFilter(advancedSecurityProduct);
    }
}
