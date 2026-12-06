package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String user;
    private String model;
    private String product;

    private GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder() {}

    public static GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder builder() {
        return new GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder();
    }

    public static GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder builder(final GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter from) {
        return new GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .user(from.user())
                .model(from.model())
                .product(from.product());
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter build() {
        return new GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter(year, month, day, user, model, product);
    }
}
