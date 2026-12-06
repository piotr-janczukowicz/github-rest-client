package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder {

    private String product;
    private String sku;
    private String model;
    private String unitType;
    private double pricePerUnit;
    private double grossQuantity;
    private double grossAmount;
    private double discountQuantity;
    private double discountAmount;
    private double netQuantity;
    private double netAmount;

    private GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder builder(final GitHubBillingPremiumRequestUsageReportUserUsageItem from) {
        return new GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder()
                .product(from.product())
                .sku(from.sku())
                .model(from.model())
                .unitType(from.unitType())
                .pricePerUnit(from.pricePerUnit())
                .grossQuantity(from.grossQuantity())
                .grossAmount(from.grossAmount())
                .discountQuantity(from.discountQuantity())
                .discountAmount(from.discountAmount())
                .netQuantity(from.netQuantity())
                .netAmount(from.netAmount());
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder grossQuantity(final double grossQuantity) {
        this.grossQuantity = grossQuantity;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder discountQuantity(final double discountQuantity) {
        this.discountQuantity = discountQuantity;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder netQuantity(final double netQuantity) {
        this.netQuantity = netQuantity;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserUsageItem build() {
        return new GitHubBillingPremiumRequestUsageReportUserUsageItem(product, sku, model, unitType, pricePerUnit, grossQuantity, grossAmount, discountQuantity, discountAmount, netQuantity, netAmount);
    }
}
