package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAlertDismissalRequestOrganizationBuilder {

    private Long id;
    private String name;

    private GitHubCodeScanningAlertDismissalRequestOrganizationBuilder() {}

    public static GitHubCodeScanningAlertDismissalRequestOrganizationBuilder builder() {
        return new GitHubCodeScanningAlertDismissalRequestOrganizationBuilder();
    }

    public static GitHubCodeScanningAlertDismissalRequestOrganizationBuilder builder(final GitHubCodeScanningAlertDismissalRequestOrganization from) {
        return new GitHubCodeScanningAlertDismissalRequestOrganizationBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubCodeScanningAlertDismissalRequestOrganizationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestOrganizationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestOrganization build() {
        return new GitHubCodeScanningAlertDismissalRequestOrganization(id, name);
    }
}
