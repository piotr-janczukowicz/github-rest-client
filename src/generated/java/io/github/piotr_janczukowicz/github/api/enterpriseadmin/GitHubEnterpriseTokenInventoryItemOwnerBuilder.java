package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTokenInventoryItemOwnerBuilder {

    private Long id;
    private String login;
    private String name;

    private GitHubEnterpriseTokenInventoryItemOwnerBuilder() {}

    public static GitHubEnterpriseTokenInventoryItemOwnerBuilder builder() {
        return new GitHubEnterpriseTokenInventoryItemOwnerBuilder();
    }

    public static GitHubEnterpriseTokenInventoryItemOwnerBuilder builder(final GitHubEnterpriseTokenInventoryItemOwner from) {
        return new GitHubEnterpriseTokenInventoryItemOwnerBuilder()
                .id(from.id())
                .login(from.login())
                .name(from.name());
    }

    public GitHubEnterpriseTokenInventoryItemOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemOwnerBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemOwnerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemOwner build() {
        return new GitHubEnterpriseTokenInventoryItemOwner(id, login, name);
    }
}
