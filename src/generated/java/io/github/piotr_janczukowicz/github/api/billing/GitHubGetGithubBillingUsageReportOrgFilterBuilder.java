package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetGithubBillingUsageReportOrgFilterBuilder {

    private Integer year;
    private Integer month;
    private Integer day;

    private GitHubGetGithubBillingUsageReportOrgFilterBuilder() {}

    public static GitHubGetGithubBillingUsageReportOrgFilterBuilder builder() {
        return new GitHubGetGithubBillingUsageReportOrgFilterBuilder();
    }

    public static GitHubGetGithubBillingUsageReportOrgFilterBuilder builder(final GitHubGetGithubBillingUsageReportOrgFilter from) {
        return new GitHubGetGithubBillingUsageReportOrgFilterBuilder()
                .year(from.year())
                .month(from.month())
                .day(from.day());
    }

    public GitHubGetGithubBillingUsageReportOrgFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitHubGetGithubBillingUsageReportOrgFilterBuilder month(final Integer month) {
        this.month = month;
        return this;
    }

    public GitHubGetGithubBillingUsageReportOrgFilterBuilder day(final Integer day) {
        this.day = day;
        return this;
    }

    public GitHubGetGithubBillingUsageReportOrgFilter build() {
        return new GitHubGetGithubBillingUsageReportOrgFilter(year, month, day);
    }
}
