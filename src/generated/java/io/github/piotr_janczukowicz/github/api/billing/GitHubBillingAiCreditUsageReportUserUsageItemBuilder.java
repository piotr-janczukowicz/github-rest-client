package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingAiCreditUsageReportUserUsageItemBuilder {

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

    private GitHubBillingAiCreditUsageReportUserUsageItemBuilder() {}

    public static GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder() {
        return new GitHubBillingAiCreditUsageReportUserUsageItemBuilder();
    }

    public static GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder(final GitHubBillingAiCreditUsageReportUserUsageItem from) {
        return new GitHubBillingAiCreditUsageReportUserUsageItemBuilder()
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

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder grossQuantity(final double grossQuantity) {
        this.grossQuantity = grossQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder discountQuantity(final double discountQuantity) {
        this.discountQuantity = discountQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder netQuantity(final double netQuantity) {
        this.netQuantity = netQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserUsageItem build() {
        return new GitHubBillingAiCreditUsageReportUserUsageItem(product, sku, model, unitType, pricePerUnit, grossQuantity, grossAmount, discountQuantity, discountAmount, netQuantity, netAmount);
    }
}
