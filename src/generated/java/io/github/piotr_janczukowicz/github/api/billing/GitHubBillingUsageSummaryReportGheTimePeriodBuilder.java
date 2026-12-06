package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingUsageSummaryReportGheTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingUsageSummaryReportGheTimePeriodBuilder() {}

    public static GitHubBillingUsageSummaryReportGheTimePeriodBuilder builder() {
        return new GitHubBillingUsageSummaryReportGheTimePeriodBuilder();
    }

    public static GitHubBillingUsageSummaryReportGheTimePeriodBuilder builder(final GitHubBillingUsageSummaryReportGheTimePeriod from) {
        return new GitHubBillingUsageSummaryReportGheTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingUsageSummaryReportGheTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheTimePeriod build() {
        return new GitHubBillingUsageSummaryReportGheTimePeriod(year, month, day);
    }
}
