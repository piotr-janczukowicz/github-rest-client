package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingAiCreditUsageReportGheTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingAiCreditUsageReportGheTimePeriodBuilder() {}

    public static GitHubBillingAiCreditUsageReportGheTimePeriodBuilder builder() {
        return new GitHubBillingAiCreditUsageReportGheTimePeriodBuilder();
    }

    public static GitHubBillingAiCreditUsageReportGheTimePeriodBuilder builder(final GitHubBillingAiCreditUsageReportGheTimePeriod from) {
        return new GitHubBillingAiCreditUsageReportGheTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingAiCreditUsageReportGheTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheTimePeriod build() {
        return new GitHubBillingAiCreditUsageReportGheTimePeriod(year, month, day);
    }
}
