package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingUsageReportGheFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;
    private String costCenterId;

    private GitHubGetGithubBillingUsageReportGheFilterBuilder() {}

    public static GitHubGetGithubBillingUsageReportGheFilterBuilder builder() {
        return new GitHubGetGithubBillingUsageReportGheFilterBuilder();
    }

    public static GitHubGetGithubBillingUsageReportGheFilterBuilder builder(final GitHubGetGithubBillingUsageReportGheFilter from) {
        return new GitHubGetGithubBillingUsageReportGheFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day())
                .costCenterId(from.costCenterId());
    }

    public GitHubGetGithubBillingUsageReportGheFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingUsageReportGheFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingUsageReportGheFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingUsageReportGheFilterBuilder costCenterId(final String costCenterId) {
        this.costCenterId = costCenterId;
        return this;
    }

    public GitHubGetGithubBillingUsageReportGheFilter build() {
        return new GitHubGetGithubBillingUsageReportGheFilter(year, month, day, costCenterId);
    }
}
