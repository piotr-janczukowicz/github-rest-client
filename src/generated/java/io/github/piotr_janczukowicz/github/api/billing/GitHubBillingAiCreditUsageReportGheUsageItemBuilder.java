package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingAiCreditUsageReportGheUsageItemBuilder {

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
    private Long tokenInput;
    private Long tokenOutput;
    private Long tokenImageInput;
    private Long tokenImageOutput;
    private Long tokenCacheRead;
    private Long tokenCacheWrite;

    private GitHubBillingAiCreditUsageReportGheUsageItemBuilder() {}

    public static GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder() {
        return new GitHubBillingAiCreditUsageReportGheUsageItemBuilder();
    }

    public static GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder(final GitHubBillingAiCreditUsageReportGheUsageItem from) {
        return new GitHubBillingAiCreditUsageReportGheUsageItemBuilder()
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
                .netAmount(from.netAmount())
                .tokenInput(from.tokenInput())
                .tokenOutput(from.tokenOutput())
                .tokenImageInput(from.tokenImageInput())
                .tokenImageOutput(from.tokenImageOutput())
                .tokenCacheRead(from.tokenCacheRead())
                .tokenCacheWrite(from.tokenCacheWrite());
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder grossQuantity(final double grossQuantity) {
        this.grossQuantity = grossQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder discountQuantity(final double discountQuantity) {
        this.discountQuantity = discountQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder netQuantity(final double netQuantity) {
        this.netQuantity = netQuantity;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder tokenInput(final Long tokenInput) {
        this.tokenInput = tokenInput;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder tokenOutput(final Long tokenOutput) {
        this.tokenOutput = tokenOutput;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder tokenImageInput(final Long tokenImageInput) {
        this.tokenImageInput = tokenImageInput;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder tokenImageOutput(final Long tokenImageOutput) {
        this.tokenImageOutput = tokenImageOutput;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder tokenCacheRead(final Long tokenCacheRead) {
        this.tokenCacheRead = tokenCacheRead;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItemBuilder tokenCacheWrite(final Long tokenCacheWrite) {
        this.tokenCacheWrite = tokenCacheWrite;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheUsageItem build() {
        return new GitHubBillingAiCreditUsageReportGheUsageItem(product, sku, model, unitType, pricePerUnit, grossQuantity, grossAmount, discountQuantity, discountAmount, netQuantity, netAmount, tokenInput, tokenOutput, tokenImageInput, tokenImageOutput, tokenCacheRead, tokenCacheWrite);
    }
}
