package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String organization;
    private String user;
    private String model;
    private String product;
    private String costCenterId;

    private GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder() {}

    public static GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder builder() {
        return new GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder();
    }

    public static GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder builder(final GitHubGetGithubBillingAiCreditUsageReportGheFilter from) {
        return new GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .organization(from.organization())
                .user(from.user())
                .model(from.model())
                .product(from.product())
                .costCenterId(from.costCenterId());
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder costCenterId(final String costCenterId) {
        this.costCenterId = costCenterId;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportGheFilter build() {
        return new GitHubGetGithubBillingAiCreditUsageReportGheFilter(year, month, day, organization, user, model, product, costCenterId);
    }
}
