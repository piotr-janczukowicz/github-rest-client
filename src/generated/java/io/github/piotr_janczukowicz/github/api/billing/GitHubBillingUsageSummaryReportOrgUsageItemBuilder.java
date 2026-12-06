package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingUsageSummaryReportOrgUsageItemBuilder {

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

    private GitHubBillingUsageSummaryReportOrgUsageItemBuilder() {}

    public static GitHubBillingUsageSummaryReportOrgUsageItemBuilder builder() {
        return new GitHubBillingUsageSummaryReportOrgUsageItemBuilder();
    }

    public static GitHubBillingUsageSummaryReportOrgUsageItemBuilder builder(final GitHubBillingUsageSummaryReportOrgUsageItem from) {
        return new GitHubBillingUsageSummaryReportOrgUsageItemBuilder()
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

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder grossQuantity(final double grossQuantity) {
        this.grossQuantity = grossQuantity;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder discountQuantity(final double discountQuantity) {
        this.discountQuantity = discountQuantity;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder netQuantity(final double netQuantity) {
        this.netQuantity = netQuantity;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgUsageItem build() {
        return new GitHubBillingUsageSummaryReportOrgUsageItem(product, sku, unitType, pricePerUnit, grossQuantity, grossAmount, discountQuantity, discountAmount, netQuantity, netAmount);
    }
}
