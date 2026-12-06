package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageLicenseCheckBuilder {

    private GitHubManageLicenseCheckStatus status;

    private GitHubManageLicenseCheckBuilder() {}

    public static GitHubManageLicenseCheckBuilder builder() {
        return new GitHubManageLicenseCheckBuilder();
    }

    public static GitHubManageLicenseCheckBuilder builder(final GitHubManageLicenseCheck from) {
        return new GitHubManageLicenseCheckBuilder()
                .status(from.status());
    }

    public GitHubManageLicenseCheckBuilder status(final GitHubManageLicenseCheckStatus status) {
        this.status = status;
        return this;
    }

    public GitHubManageLicenseCheck build() {
        return new GitHubManageLicenseCheck(status);
    }
}
