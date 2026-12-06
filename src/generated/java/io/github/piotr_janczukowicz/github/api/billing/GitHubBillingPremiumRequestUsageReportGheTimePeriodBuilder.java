package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder builder(final GitHubBillingPremiumRequestUsageReportGheTimePeriod from) {
        return new GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheTimePeriod build() {
        return new GitHubBillingPremiumRequestUsageReportGheTimePeriod(year, month, day);
    }
}
