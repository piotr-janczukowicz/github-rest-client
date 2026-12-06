package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingUsageSummaryReportGheCostCenterBuilder {

    private String id;
    private String name;

    private GitHubBillingUsageSummaryReportGheCostCenterBuilder() {}

    public static GitHubBillingUsageSummaryReportGheCostCenterBuilder builder() {
        return new GitHubBillingUsageSummaryReportGheCostCenterBuilder();
    }

    public static GitHubBillingUsageSummaryReportGheCostCenterBuilder builder(final GitHubBillingUsageSummaryReportGheCostCenter from) {
        return new GitHubBillingUsageSummaryReportGheCostCenterBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubBillingUsageSummaryReportGheCostCenterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheCostCenterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBillingUsageSummaryReportGheCostCenter build() {
        return new GitHubBillingUsageSummaryReportGheCostCenter(id, name);
    }
}
