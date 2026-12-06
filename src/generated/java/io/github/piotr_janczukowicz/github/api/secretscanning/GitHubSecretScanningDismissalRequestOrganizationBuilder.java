package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningDismissalRequestOrganizationBuilder {

    private Long id;
    private String name;

    private GitHubSecretScanningDismissalRequestOrganizationBuilder() {}

    public static GitHubSecretScanningDismissalRequestOrganizationBuilder builder() {
        return new GitHubSecretScanningDismissalRequestOrganizationBuilder();
    }

    public static GitHubSecretScanningDismissalRequestOrganizationBuilder builder(final GitHubSecretScanningDismissalRequestOrganization from) {
        return new GitHubSecretScanningDismissalRequestOrganizationBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubSecretScanningDismissalRequestOrganizationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningDismissalRequestOrganizationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSecretScanningDismissalRequestOrganization build() {
        return new GitHubSecretScanningDismissalRequestOrganization(id, name);
    }
}
