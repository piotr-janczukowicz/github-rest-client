package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingUsageReportUserFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;

    private GitHubGetGithubBillingUsageReportUserFilterBuilder() {}

    public static GitHubGetGithubBillingUsageReportUserFilterBuilder builder() {
        return new GitHubGetGithubBillingUsageReportUserFilterBuilder();
    }

    public static GitHubGetGithubBillingUsageReportUserFilterBuilder builder(final GitHubGetGithubBillingUsageReportUserFilter from) {
        return new GitHubGetGithubBillingUsageReportUserFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubGetGithubBillingUsageReportUserFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingUsageReportUserFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingUsageReportUserFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingUsageReportUserFilter build() {
        return new GitHubGetGithubBillingUsageReportUserFilter(year, month, day);
    }
}
