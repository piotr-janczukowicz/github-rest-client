package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder() {}

    public static GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder builder() {
        return new GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder();
    }

    public static GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder builder(final GitHubBillingAiCreditUsageReportOrgTimePeriod from) {
        return new GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgTimePeriod build() {
        return new GitHubBillingAiCreditUsageReportOrgTimePeriod(year, month, day);
    }
}
