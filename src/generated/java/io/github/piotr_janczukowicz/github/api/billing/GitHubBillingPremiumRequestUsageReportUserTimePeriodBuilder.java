package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder builder(final GitHubBillingPremiumRequestUsageReportUserTimePeriod from) {
        return new GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserTimePeriod build() {
        return new GitHubBillingPremiumRequestUsageReportUserTimePeriod(year, month, day);
    }
}
