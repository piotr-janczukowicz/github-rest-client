package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarketplacePurchaseBuilder {

    private String url;
    private String type;
    private long id;
    private String login;
    private String organizationBillingEmail;
    private String email;
    private GitHubMarketplacePurchaseMarketplacePendingChange marketplacePendingChange;
    private GitHubMarketplacePurchaseMarketplacePurchase marketplacePurchase;

    private GitHubMarketplacePurchaseBuilder() {}

    public static GitHubMarketplacePurchaseBuilder builder() {
        return new GitHubMarketplacePurchaseBuilder();
    }

    public static GitHubMarketplacePurchaseBuilder builder(final GitHubMarketplacePurchase from) {
        return new GitHubMarketplacePurchaseBuilder()
                .url(from.url())
                .type(from.type())
                .id(from.id())
                .login(from.login())
                .organizationBillingEmail(from.organizationBillingEmail())
                .email(from.email())
                .marketplacePendingChange(from.marketplacePendingChange())
                .marketplacePurchase(from.marketplacePurchase());
    }

    public GitHubMarketplacePurchaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubMarketplacePurchaseBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubMarketplacePurchaseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubMarketplacePurchaseBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubMarketplacePurchaseBuilder organizationBillingEmail(final String organizationBillingEmail) {
        this.organizationBillingEmail = organizationBillingEmail;
        return this;
    }

    public GitHubMarketplacePurchaseBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubMarketplacePurchaseBuilder marketplacePendingChange(final GitHubMarketplacePurchaseMarketplacePendingChange marketplacePendingChange) {
        this.marketplacePendingChange = marketplacePendingChange;
        return this;
    }

    public GitHubMarketplacePurchaseBuilder marketplacePurchase(final GitHubMarketplacePurchaseMarketplacePurchase marketplacePurchase) {
        this.marketplacePurchase = marketplacePurchase;
        return this;
    }

    public GitHubMarketplacePurchase build() {
        return new GitHubMarketplacePurchase(url, type, id, login, organizationBillingEmail, email, marketplacePendingChange, marketplacePurchase);
    }
}
