package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingUsageSummaryReportOrgBuilder {

    private GitHubBillingUsageSummaryReportOrgTimePeriod timePeriod;
    private String organization;
    private String repository;
    private String product;
    private String sku;
    private List<GitHubBillingUsageSummaryReportOrgUsageItem> usageItems;

    private GitHubBillingUsageSummaryReportOrgBuilder() {}

    public static GitHubBillingUsageSummaryReportOrgBuilder builder() {
        return new GitHubBillingUsageSummaryReportOrgBuilder();
    }

    public static GitHubBillingUsageSummaryReportOrgBuilder builder(final GitHubBillingUsageSummaryReportOrg from) {
        return new GitHubBillingUsageSummaryReportOrgBuilder()
                .timePeriod(from.timePeriod())
                .organization(from.organization())
                .repository(from.repository())
                .product(from.product())
                .sku(from.sku())
                .usageItems(from.usageItems());
    }

    public GitHubBillingUsageSummaryReportOrgBuilder timePeriod(final GitHubBillingUsageSummaryReportOrgTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgBuilder usageItems(final List<GitHubBillingUsageSummaryReportOrgUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrg build() {
        return new GitHubBillingUsageSummaryReportOrg(timePeriod, organization, repository, product, sku, usageItems);
    }
}
