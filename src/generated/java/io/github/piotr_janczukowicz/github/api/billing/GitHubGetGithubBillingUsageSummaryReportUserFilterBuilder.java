package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String repository;
    private String product;
    private String sku;

    private GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder() {}

    public static GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder builder() {
        return new GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder();
    }

    public static GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder builder(final GitHubGetGithubBillingUsageSummaryReportUserFilter from) {
        return new GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .repository(from.repository())
                .product(from.product())
                .sku(from.sku());
    }

    public GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubGetGithubBillingUsageSummaryReportUserFilter build() {
        return new GitHubGetGithubBillingUsageSummaryReportUserFilter(year, month, day, repository, product, sku);
    }
}
