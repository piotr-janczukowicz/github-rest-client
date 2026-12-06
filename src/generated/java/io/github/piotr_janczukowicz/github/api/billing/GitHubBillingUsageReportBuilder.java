package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingUsageReportBuilder {

    private List<GitHubBillingUsageReportUsageItem> usageItems;

    private GitHubBillingUsageReportBuilder() {}

    public static GitHubBillingUsageReportBuilder builder() {
        return new GitHubBillingUsageReportBuilder();
    }

    public static GitHubBillingUsageReportBuilder builder(final GitHubBillingUsageReport from) {
        return new GitHubBillingUsageReportBuilder()
                .usageItems(from.usageItems());
    }

    public GitHubBillingUsageReportBuilder usageItems(final List<GitHubBillingUsageReportUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingUsageReport build() {
        return new GitHubBillingUsageReport(usageItems);
    }
}
