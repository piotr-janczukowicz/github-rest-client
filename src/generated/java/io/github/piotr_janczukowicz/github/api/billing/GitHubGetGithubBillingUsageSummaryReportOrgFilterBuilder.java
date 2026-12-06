package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String repository;
    private String product;
    private String sku;

    private GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder() {}

    public static GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder builder() {
        return new GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder();
    }

    public static GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder builder(final GitHubGetGithubBillingUsageSummaryReportOrgFilter from) {
        return new GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .repository(from.repository())
                .product(from.product())
                .sku(from.sku());
    }

    public GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportOrgFilter build() {
        return new GitHubGetGithubBillingUsageSummaryReportOrgFilter(year, month, day, repository, product, sku);
    }
}
