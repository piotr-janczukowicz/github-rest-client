package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubBillingUsageReportUsageItemBuilder {

    private LocalDate date;
    private String product;
    private String sku;
    private int quantity;
    private String unitType;
    private double pricePerUnit;
    private double grossAmount;
    private double discountAmount;
    private double netAmount;
    private String organizationName;
    private String repositoryName;

    private GitHubBillingUsageReportUsageItemBuilder() {}

    public static GitHubBillingUsageReportUsageItemBuilder builder() {
        return new GitHubBillingUsageReportUsageItemBuilder();
    }

    public static GitHubBillingUsageReportUsageItemBuilder builder(final GitHubBillingUsageReportUsageItem from) {
        return new GitHubBillingUsageReportUsageItemBuilder()
                .date(from.date())
                .product(from.product())
                .sku(from.sku())
                .quantity(from.quantity())
                .unitType(from.unitType())
                .pricePerUnit(from.pricePerUnit())
                .grossAmount(from.grossAmount())
                .discountAmount(from.discountAmount())
                .netAmount(from.netAmount())
                .organizationName(from.organizationName())
                .repositoryName(from.repositoryName());
    }

    public GitHubBillingUsageReportUsageItemBuilder date(final LocalDate date) {
        this.date = date;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder quantity(final int quantity) {
        this.quantity = quantity;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder unitType(final String unitType) {
        this.unitType = unitType;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder pricePerUnit(final double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder grossAmount(final double grossAmount) {
        this.grossAmount = grossAmount;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder discountAmount(final double discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder netAmount(final double netAmount) {
        this.netAmount = netAmount;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder organizationName(final String organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubBillingUsageReportUsageItemBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubBillingUsageReportUsageItem build() {
        return new GitHubBillingUsageReportUsageItem(date, product, sku, quantity, unitType, pricePerUnit, grossAmount, discountAmount, netAmount, organizationName, repositoryName);
    }
}
