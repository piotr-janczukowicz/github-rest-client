package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String model;
    private String product;

    private GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder() {}

    public static GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder builder() {
        return new GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder();
    }

    public static GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder builder(final GitHubGetGithubBillingPremiumRequestUsageReportUserFilter from) {
        return new GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .model(from.model())
                .product(from.product());
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportUserFilter build() {
        return new GitHubGetGithubBillingPremiumRequestUsageReportUserFilter(year, month, day, model, product);
    }
}
