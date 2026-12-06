package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingAiCreditUsageReportOrgUsageItemBuilder {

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

    private GitHubBillingAiCreditUsageReportOrgUsageItemBuilder() {}

    public static GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder() {
        return new GitHubBillingAiCreditUsageReportOrgUsageItemBuilder();
    }

    public static GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder(final GitHubBillingAiCreditUsageReportOrgUsageItem from) {
        return new GitHubBillingAiCreditUsageReportOrgUsageItemBuilder()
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

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder grossQuantity(final double grossQuantity) {
        this.grossQuantity = grossQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder discountQuantity(final double discountQuantity) {
        this.discountQuantity = discountQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder netQuantity(final double netQuantity) {
        this.netQuantity = netQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgUsageItem build() {
        return new GitHubBillingAiCreditUsageReportOrgUsageItem(product, sku, model, unitType, pricePerUnit, grossQuantity, grossAmount, discountQuantity, discountAmount, netQuantity, netAmount);
    }
}
