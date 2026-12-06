package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTokenInventoryItemApplicationBuilder {

    private Long id;
    private String name;

    private GitHubEnterpriseTokenInventoryItemApplicationBuilder() {}

    public static GitHubEnterpriseTokenInventoryItemApplicationBuilder builder() {
        return new GitHubEnterpriseTokenInventoryItemApplicationBuilder();
    }

    public static GitHubEnterpriseTokenInventoryItemApplicationBuilder builder(final GitHubEnterpriseTokenInventoryItemApplication from) {
        return new GitHubEnterpriseTokenInventoryItemApplicationBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubEnterpriseTokenInventoryItemApplicationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemApplicationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseTokenInventoryItemApplication build() {
        return new GitHubEnterpriseTokenInventoryItemApplication(id, name);
    }
}
