package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseLicensePolicyItemLicensesBuilder {

    private List<GitHubEnterpriseLicensePolicyItemLicense> allowed;

    private GitHubEnterpriseLicensePolicyItemLicensesBuilder() {}

    public static GitHubEnterpriseLicensePolicyItemLicensesBuilder builder() {
        return new GitHubEnterpriseLicensePolicyItemLicensesBuilder();
    }

    public static GitHubEnterpriseLicensePolicyItemLicensesBuilder builder(final GitHubEnterpriseLicensePolicyItemLicenses from) {
        return new GitHubEnterpriseLicensePolicyItemLicensesBuilder()
                .allowed(from.allowed());
    }

    public GitHubEnterpriseLicensePolicyItemLicensesBuilder allowed(final List<GitHubEnterpriseLicensePolicyItemLicense> allowed) {
        this.allowed = allowed;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemLicenses build() {
        return new GitHubEnterpriseLicensePolicyItemLicenses(allowed);
    }
}
