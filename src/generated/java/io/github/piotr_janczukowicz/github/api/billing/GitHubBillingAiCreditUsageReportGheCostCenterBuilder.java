package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBillingAiCreditUsageReportGheCostCenterBuilder {

    private String id;
    private String name;

    private GitHubBillingAiCreditUsageReportGheCostCenterBuilder() {}

    public static GitHubBillingAiCreditUsageReportGheCostCenterBuilder builder() {
        return new GitHubBillingAiCreditUsageReportGheCostCenterBuilder();
    }

    public static GitHubBillingAiCreditUsageReportGheCostCenterBuilder builder(final GitHubBillingAiCreditUsageReportGheCostCenter from) {
        return new GitHubBillingAiCreditUsageReportGheCostCenterBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubBillingAiCreditUsageReportGheCostCenterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheCostCenterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheCostCenter build() {
        return new GitHubBillingAiCreditUsageReportGheCostCenter(id, name);
    }
}
