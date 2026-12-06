package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubInstallableOrganizationBuilder {

    private long id;
    private String login;
    private String accessibleRepositoriesUrl;

    private GitHubInstallableOrganizationBuilder() {}

    public static GitHubInstallableOrganizationBuilder builder() {
        return new GitHubInstallableOrganizationBuilder();
    }

    public static GitHubInstallableOrganizationBuilder builder(final GitHubInstallableOrganization from) {
        return new GitHubInstallableOrganizationBuilder()
                .id(from.id())
                .login(from.login())
                .accessibleRepositoriesUrl(from.accessibleRepositoriesUrl());
    }

    public GitHubInstallableOrganizationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubInstallableOrganizationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubInstallableOrganizationBuilder accessibleRepositoriesUrl(final String accessibleRepositoriesUrl) {
        this.accessibleRepositoriesUrl = accessibleRepositoriesUrl;
        return this;
    }

    public GitHubInstallableOrganization build() {
        return new GitHubInstallableOrganization(id, login, accessibleRepositoriesUrl);
    }
}
