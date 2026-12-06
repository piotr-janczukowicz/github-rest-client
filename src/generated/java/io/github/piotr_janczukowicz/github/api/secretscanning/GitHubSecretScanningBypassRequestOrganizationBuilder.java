package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningBypassRequestOrganizationBuilder {

    private Long id;
    private String name;

    private GitHubSecretScanningBypassRequestOrganizationBuilder() {}

    public static GitHubSecretScanningBypassRequestOrganizationBuilder builder() {
        return new GitHubSecretScanningBypassRequestOrganizationBuilder();
    }

    public static GitHubSecretScanningBypassRequestOrganizationBuilder builder(final GitHubSecretScanningBypassRequestOrganization from) {
        return new GitHubSecretScanningBypassRequestOrganizationBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubSecretScanningBypassRequestOrganizationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningBypassRequestOrganizationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSecretScanningBypassRequestOrganization build() {
        return new GitHubSecretScanningBypassRequestOrganization(id, name);
    }
}
