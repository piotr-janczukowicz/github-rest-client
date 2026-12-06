package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder {

    private Long id;
    private String login;

    private GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder() {}

    public static GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder builder() {
        return new GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder();
    }

    public static GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder builder(final GitHubEnterpriseTokenInventoryItemAuthorizedOrganization from) {
        return new GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder()
                .id(from.id())
                .login(from.login());
    }

    public GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemAuthorizedOrganization build() {
        return new GitHubEnterpriseTokenInventoryItemAuthorizedOrganization(id, login);
    }
}
