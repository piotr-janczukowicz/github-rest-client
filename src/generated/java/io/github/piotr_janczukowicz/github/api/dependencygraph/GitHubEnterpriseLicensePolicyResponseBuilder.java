package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubEnterpriseLicensePolicyResponseBuilder {

    private Instant createdAt;
    private GitHubEnterpriseLicensePolicyItemLicenses licenses;
    private List<GitHubEnterpriseLicensePolicyItemPackage> packages;

    private GitHubEnterpriseLicensePolicyResponseBuilder() {}

    public static GitHubEnterpriseLicensePolicyResponseBuilder builder() {
        return new GitHubEnterpriseLicensePolicyResponseBuilder();
    }

    public static GitHubEnterpriseLicensePolicyResponseBuilder builder(final GitHubEnterpriseLicensePolicyResponse from) {
        return new GitHubEnterpriseLicensePolicyResponseBuilder()
                .createdAt(from.createdAt())
                .licenses(from.licenses())
                .packages(from.packages());
    }

    public GitHubEnterpriseLicensePolicyResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnterpriseLicensePolicyResponseBuilder licenses(final GitHubEnterpriseLicensePolicyItemLicenses licenses) {
        this.licenses = licenses;
        return this;
    }

    public GitHubEnterpriseLicensePolicyResponseBuilder packages(final List<GitHubEnterpriseLicensePolicyItemPackage> packages) {
        this.packages = packages;
        return this;
    }

    public GitHubEnterpriseLicensePolicyResponse build() {
        return new GitHubEnterpriseLicensePolicyResponse(createdAt, licenses, packages);
    }
}
