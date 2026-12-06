package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubMarketplaceListingPlanBuilder {

    private String url;
    private String accountsUrl;
    private long id;
    private int number;
    private String name;
    private String description;
    private int monthlyPriceInCents;
    private int yearlyPriceInCents;
    private GitHubMarketplaceListingPlanPriceModel priceModel;
    private boolean hasFreeTrial;
    private String unitName;
    private String state;
    private List<String> bullets;

    private GitHubMarketplaceListingPlanBuilder() {}

    public static GitHubMarketplaceListingPlanBuilder builder() {
        return new GitHubMarketplaceListingPlanBuilder();
    }

    public static GitHubMarketplaceListingPlanBuilder builder(final GitHubMarketplaceListingPlan from) {
        return new GitHubMarketplaceListingPlanBuilder()
                .url(from.url())
                .accountsUrl(from.accountsUrl())
                .id(from.id())
                .number(from.number())
                .name(from.name())
                .description(from.description())
                .monthlyPriceInCents(from.monthlyPriceInCents())
                .yearlyPriceInCents(from.yearlyPriceInCents())
                .priceModel(from.priceModel())
                .hasFreeTrial(from.hasFreeTrial())
                .unitName(from.unitName())
                .state(from.state())
                .bullets(from.bullets());
    }

    public GitHubMarketplaceListingPlanBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder accountsUrl(final String accountsUrl) {
        this.accountsUrl = accountsUrl;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder monthlyPriceInCents(final int monthlyPriceInCents) {
        this.monthlyPriceInCents = monthlyPriceInCents;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder yearlyPriceInCents(final int yearlyPriceInCents) {
        this.yearlyPriceInCents = yearlyPriceInCents;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder priceModel(final GitHubMarketplaceListingPlanPriceModel priceModel) {
        this.priceModel = priceModel;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder hasFreeTrial(final boolean hasFreeTrial) {
        this.hasFreeTrial = hasFreeTrial;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder unitName(final String unitName) {
        this.unitName = unitName;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubMarketplaceListingPlanBuilder bullets(final List<String> bullets) {
        this.bullets = bullets;
        return this;
    }

    public GitHubMarketplaceListingPlan build() {
        return new GitHubMarketplaceListingPlan(url, accountsUrl, id, number, name, description, monthlyPriceInCents, yearlyPriceInCents, priceModel, hasFreeTrial, unitName, state, bullets);
    }
}
