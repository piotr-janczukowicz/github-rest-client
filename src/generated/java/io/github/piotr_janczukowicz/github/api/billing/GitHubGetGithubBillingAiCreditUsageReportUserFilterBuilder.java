package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String model;
    private String product;

    private GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder() {}

    public static GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder builder() {
        return new GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder();
    }

    public static GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder builder(final GitHubGetGithubBillingAiCreditUsageReportUserFilter from) {
        return new GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .model(from.model())
                .product(from.product());
    }

    public GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportUserFilter build() {
        return new GitHubGetGithubBillingAiCreditUsageReportUserFilter(year, month, day, model, product);
    }
}
