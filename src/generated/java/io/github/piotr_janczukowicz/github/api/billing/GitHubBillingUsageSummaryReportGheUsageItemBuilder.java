package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingUsageSummaryReportGheUsageItemBuilder {

    private String product;
    private String sku;
    private String unitType;
    private double pricePerUnit;
    private double grossQuantity;
    private double grossAmount;
    private double discountQuantity;
    private double discountAmount;
    private double netQuantity;
    private double netAmount;

    private GitHubBillingUsageSummaryReportGheUsageItemBuilder() {}

    public static GitHubBillingUsageSummaryReportGheUsageItemBuilder builder() {
        return new GitHubBillingUsageSummaryReportGheUsageItemBuilder();
    }

    public static GitHubBillingUsageSummaryReportGheUsageItemBuilder builder(final GitHubBillingUsageSummaryReportGheUsageItem from) {
        return new GitHubBillingUsageSummaryReportGheUsageItemBuilder()
                .product(from.product())
                .sku(from.sku())
                .unitType(from.unitType())
                .pricePerUnit(from.pricePerUnit())
                .grossQuantity(from.grossQuantity())
                .grossAmount(from.grossAmount())
                .discountQuantity(from.discountQuantity())
                .discountAmount(from.discountAmount())
                .netQuantity(from.netQuantity())
                .netAmount(from.netAmount());
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder grossQuantity(final double grossQuantity) {
        this.grossQuantity = grossQuantity;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder discountQuantity(final double discountQuantity) {
        this.discountQuantity = discountQuantity;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder netQuantity(final double netQuantity) {
        this.netQuantity = netQuantity;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheUsageItem build() {
        return new GitHubBillingUsageSummaryReportGheUsageItem(product, sku, unitType, pricePerUnit, grossQuantity, grossAmount, discountQuantity, discountAmount, netQuantity, netAmount);
    }
}
