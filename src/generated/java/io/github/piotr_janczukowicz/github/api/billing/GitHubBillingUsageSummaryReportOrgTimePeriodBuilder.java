package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingUsageSummaryReportOrgTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingUsageSummaryReportOrgTimePeriodBuilder() {}

    public static GitHubBillingUsageSummaryReportOrgTimePeriodBuilder builder() {
        return new GitHubBillingUsageSummaryReportOrgTimePeriodBuilder();
    }

    public static GitHubBillingUsageSummaryReportOrgTimePeriodBuilder builder(final GitHubBillingUsageSummaryReportOrgTimePeriod from) {
        return new GitHubBillingUsageSummaryReportOrgTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingUsageSummaryReportOrgTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingUsageSummaryReportOrgTimePeriod build() {
        return new GitHubBillingUsageSummaryReportOrgTimePeriod(year, month, day);
    }
}
