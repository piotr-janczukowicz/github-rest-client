package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String organization;
    private String user;
    private String model;
    private String product;
    private String costCenterId;

    private GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder() {}

    public static GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder builder() {
        return new GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder();
    }

    public static GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder builder(final GitHubGetGithubBillingPremiumRequestUsageReportGheFilter from) {
        return new GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .organization(from.organization())
                .user(from.user())
                .model(from.model())
                .product(from.product())
                .costCenterId(from.costCenterId());
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder costCenterId(final String costCenterId) {
        this.costCenterId = costCenterId;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportGheFilter build() {
        return new GitHubGetGithubBillingPremiumRequestUsageReportGheFilter(year, month, day, organization, user, model, product, costCenterId);
    }
}
