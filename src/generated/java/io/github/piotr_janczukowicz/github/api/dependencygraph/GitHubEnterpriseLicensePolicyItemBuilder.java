package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseLicensePolicyItemBuilder {

    private GitHubEnterpriseLicensePolicyItemLicenses licenses;
    private List<GitHubEnterpriseLicensePolicyItemPackage> packages;

    private GitHubEnterpriseLicensePolicyItemBuilder() {}

    public static GitHubEnterpriseLicensePolicyItemBuilder builder() {
        return new GitHubEnterpriseLicensePolicyItemBuilder();
    }

    public static GitHubEnterpriseLicensePolicyItemBuilder builder(final GitHubEnterpriseLicensePolicyItem from) {
        return new GitHubEnterpriseLicensePolicyItemBuilder()
                .licenses(from.licenses())
                .packages(from.packages());
    }

    public GitHubEnterpriseLicensePolicyItemBuilder licenses(final GitHubEnterpriseLicensePolicyItemLicenses licenses) {
        this.licenses = licenses;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemBuilder packages(final List<GitHubEnterpriseLicensePolicyItemPackage> packages) {
        this.packages = packages;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItem build() {
        return new GitHubEnterpriseLicensePolicyItem(licenses, packages);
    }
}
