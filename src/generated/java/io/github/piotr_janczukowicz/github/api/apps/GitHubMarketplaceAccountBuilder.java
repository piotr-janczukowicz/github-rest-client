package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarketplaceAccountBuilder {

    private String url;
    private long id;
    private String type;
    private String nodeId;
    private String login;
    private String email;
    private String organizationBillingEmail;

    private GitHubMarketplaceAccountBuilder() {}

    public static GitHubMarketplaceAccountBuilder builder() {
        return new GitHubMarketplaceAccountBuilder();
    }

    public static GitHubMarketplaceAccountBuilder builder(final GitHubMarketplaceAccount from) {
        return new GitHubMarketplaceAccountBuilder()
                .url(from.url())
                .id(from.id())
                .type(from.type())
                .nodeId(from.nodeId())
                .login(from.login())
                .email(from.email())
                .organizationBillingEmail(from.organizationBillingEmail());
    }

    public GitHubMarketplaceAccountBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubMarketplaceAccountBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubMarketplaceAccountBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubMarketplaceAccountBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubMarketplaceAccountBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubMarketplaceAccountBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubMarketplaceAccountBuilder organizationBillingEmail(final String organizationBillingEmail) {
        this.organizationBillingEmail = organizationBillingEmail;
        return this;
    }

    public GitHubMarketplaceAccount build() {
        return new GitHubMarketplaceAccount(url, id, type, nodeId, login, email, organizationBillingEmail);
    }
}
