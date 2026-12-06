package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingUsageSummaryReportGheBuilder {

    private GitHubBillingUsageSummaryReportGheTimePeriod timePeriod;
    private String enterprise;
    private String organization;
    private String repository;
    private String product;
    private String sku;
    private GitHubBillingUsageSummaryReportGheCostCenter costCenter;
    private List<GitHubBillingUsageSummaryReportGheUsageItem> usageItems;

    private GitHubBillingUsageSummaryReportGheBuilder() {}

    public static GitHubBillingUsageSummaryReportGheBuilder builder() {
        return new GitHubBillingUsageSummaryReportGheBuilder();
    }

    public static GitHubBillingUsageSummaryReportGheBuilder builder(final GitHubBillingUsageSummaryReportGhe from) {
        return new GitHubBillingUsageSummaryReportGheBuilder()
                .timePeriod(from.timePeriod())
                .enterprise(from.enterprise())
                .organization(from.organization())
                .repository(from.repository())
                .product(from.product())
                .sku(from.sku())
                .costCenter(from.costCenter())
                .usageItems(from.usageItems());
    }

    public GitHubBillingUsageSummaryReportGheBuilder timePeriod(final GitHubBillingUsageSummaryReportGheTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheBuilder enterprise(final String enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheBuilder costCenter(final GitHubBillingUsageSummaryReportGheCostCenter costCenter) {
        this.costCenter = costCenter;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheBuilder usageItems(final List<GitHubBillingUsageSummaryReportGheUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingUsageSummaryReportGhe build() {
        return new GitHubBillingUsageSummaryReportGhe(timePeriod, enterprise, organization, repository, product, sku, costCenter, usageItems);
    }
}
