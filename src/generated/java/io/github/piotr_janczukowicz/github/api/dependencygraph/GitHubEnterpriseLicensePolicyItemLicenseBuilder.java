package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubEnterpriseLicensePolicyItemLicenseBuilder {

    private String spdxId;
    private Instant addedAt;

    private GitHubEnterpriseLicensePolicyItemLicenseBuilder() {}

    public static GitHubEnterpriseLicensePolicyItemLicenseBuilder builder() {
        return new GitHubEnterpriseLicensePolicyItemLicenseBuilder();
    }

    public static GitHubEnterpriseLicensePolicyItemLicenseBuilder builder(final GitHubEnterpriseLicensePolicyItemLicense from) {
        return new GitHubEnterpriseLicensePolicyItemLicenseBuilder()
                .spdxId(from.spdxId())
                .addedAt(from.addedAt());
    }

    public GitHubEnterpriseLicensePolicyItemLicenseBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemLicenseBuilder addedAt(final Instant addedAt) {
        this.addedAt = addedAt;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemLicense build() {
        return new GitHubEnterpriseLicensePolicyItemLicense(spdxId, addedAt);
    }
}
