package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder {

    private GitHubAdvancedSecurityProduct advancedSecurityProduct;

    private GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder() {}

    public static GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder builder() {
        return new GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder();
    }

    public static GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder builder(final GitHubGetGithubAdvancedSecurityBillingGheFilter from) {
        return new GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder()
                .advancedSecurityProduct(from.advancedSecurityProduct());
    }

    public GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder advancedSecurityProduct(final GitHubAdvancedSecurityProduct advancedSecurityProduct) {
        this.advancedSecurityProduct = advancedSecurityProduct;
        return this;
    }

    public GitHubGetGithubAdvancedSecurityBillingGheFilter build() {
        return new GitHubGetGithubAdvancedSecurityBillingGheFilter(advancedSecurityProduct);
    }
}
