package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder {

    private String id;
    private String name;

    private GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder builder(final GitHubBillingPremiumRequestUsageReportGheCostCenter from) {
        return new GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheCostCenter build() {
        return new GitHubBillingPremiumRequestUsageReportGheCostCenter(id, name);
    }
}
