package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String user;
    private String model;
    private String product;

    private GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder() {}

    public static GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder builder() {
        return new GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder();
    }

    public static GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder builder(final GitHubGetGithubBillingAiCreditUsageReportOrgFilter from) {
        return new GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .user(from.user())
                .model(from.model())
                .product(from.product());
    }

    public GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubGetGithubBillingAiCreditUsageReportOrgFilter build() {
        return new GitHubGetGithubBillingAiCreditUsageReportOrgFilter(year, month, day, user, model, product);
    }
}
