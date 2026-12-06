package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLicenseUploadFilterBuilder {

    private Boolean apply;

    private GitHubLicenseUploadFilterBuilder() {}

    public static GitHubLicenseUploadFilterBuilder builder() {
        return new GitHubLicenseUploadFilterBuilder();
    }

    public static GitHubLicenseUploadFilterBuilder builder(final GitHubLicenseUploadFilter from) {
        return new GitHubLicenseUploadFilterBuilder()
                .apply(from.apply());
    }

    public GitHubLicenseUploadFilterBuilder apply(final Boolean apply) {
        this.apply = apply;
        return this;
    }

    public GitHubLicenseUploadFilter build() {
        return new GitHubLicenseUploadFilter(apply);
    }
}
