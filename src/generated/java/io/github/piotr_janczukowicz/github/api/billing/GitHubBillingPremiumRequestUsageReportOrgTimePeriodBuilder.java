package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder {

    private int year;
    private Integer month;
    private Integer day;

    private GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder builder(final GitHubBillingPremiumRequestUsageReportOrgTimePeriod from) {
        return new GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder year(final int year) {
        this.year = year;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrgTimePeriod build() {
        return new GitHubBillingPremiumRequestUsageReportOrgTimePeriod(year, month, day);
    }
}
