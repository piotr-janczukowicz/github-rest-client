package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubBillingUsageReportUserUsageItemBuilder {

    private LocalDate date;
    private String product;
    private String sku;
    private int quantity;
    private String unitType;
    private double pricePerUnit;
    private double grossAmount;
    private double discountAmount;
    private double netAmount;
    private String repositoryName;

    private GitHubBillingUsageReportUserUsageItemBuilder() {}

    public static GitHubBillingUsageReportUserUsageItemBuilder builder() {
        return new GitHubBillingUsageReportUserUsageItemBuilder();
    }

    public static GitHubBillingUsageReportUserUsageItemBuilder builder(final GitHubBillingUsageReportUserUsageItem from) {
        return new GitHubBillingUsageReportUserUsageItemBuilder()
                .date(from.date())
                .product(from.product())
                .sku(from.sku())
                .quantity(from.quantity())
                .unitType(from.unitType())
                .pricePerUnit(from.pricePerUnit())
                .grossAmount(from.grossAmount())
                .discountAmount(from.discountAmount())
                .netAmount(from.netAmount())
                .repositoryName(from.repositoryName());
    }

    public GitHubBillingUsageReportUserUsageItemBuilder date(final LocalDate date) {
        this.date = date;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder quantity(final int quantity) {
        this.quantity = quantity;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItemBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubBillingUsageReportUserUsageItem build() {
        return new GitHubBillingUsageReportUserUsageItem(date, product, sku, quantity, unitType, pricePerUnit, grossAmount, discountAmount, netAmount, repositoryName);
    }
}
