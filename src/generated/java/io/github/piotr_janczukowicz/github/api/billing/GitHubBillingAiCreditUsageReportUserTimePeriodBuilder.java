package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingAiCreditUsageReportUserTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingAiCreditUsageReportUserTimePeriodBuilder() {}

    public static GitHubBillingAiCreditUsageReportUserTimePeriodBuilder builder() {
        return new GitHubBillingAiCreditUsageReportUserTimePeriodBuilder();
    }

    public static GitHubBillingAiCreditUsageReportUserTimePeriodBuilder builder(final GitHubBillingAiCreditUsageReportUserTimePeriod from) {
        return new GitHubBillingAiCreditUsageReportUserTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingAiCreditUsageReportUserTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserTimePeriod build() {
        return new GitHubBillingAiCreditUsageReportUserTimePeriod(year, month, day);
    }
}
