package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder {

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

    private GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder builder(final GitHubBillingPremiumRequestUsageReportGheUsageItem from) {
        return new GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder()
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

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder grossQuantity(final double grossQuantity) {
        this.grossQuantity = grossQuantity;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder discountQuantity(final double discountQuantity) {
        this.discountQuantity = discountQuantity;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder netQuantity(final double netQuantity) {
        this.netQuantity = netQuantity;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheUsageItem build() {
        return new GitHubBillingPremiumRequestUsageReportGheUsageItem(product, sku, model, unitType, pricePerUnit, grossQuantity, grossAmount, discountQuantity, discountAmount, netQuantity, netAmount);
    }
}
