package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String organization;
    private String repository;
    private String product;
    private String sku;
    private String costCenterId;

    private GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder() {}

    public static GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder builder() {
        return new GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder();
    }

    public static GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder builder(final GitHubGetGithubBillingUsageSummaryReportGheFilter from) {
        return new GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .organization(from.organization())
                .repository(from.repository())
                .product(from.product())
                .sku(from.sku())
                .costCenterId(from.costCenterId());
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder costCenterId(final String costCenterId) {
        this.costCenterId = costCenterId;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportGheFilter build() {
        return new GitHubGetGithubBillingUsageSummaryReportGheFilter(year, month, day, organization, repository, product, sku, costCenterId);
    }
}
