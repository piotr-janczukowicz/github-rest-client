package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingUsageSummaryReportUserTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingUsageSummaryReportUserTimePeriodBuilder() {}

    public static GitHubBillingUsageSummaryReportUserTimePeriodBuilder builder() {
        return new GitHubBillingUsageSummaryReportUserTimePeriodBuilder();
    }

    public static GitHubBillingUsageSummaryReportUserTimePeriodBuilder builder(final GitHubBillingUsageSummaryReportUserTimePeriod from) {
        return new GitHubBillingUsageSummaryReportUserTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingUsageSummaryReportUserTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingUsageSummaryReportUserTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingUsageSummaryReportUserTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingUsageSummaryReportUserTimePeriod build() {
        return new GitHubBillingUsageSummaryReportUserTimePeriod(year, month, day);
    }
}
