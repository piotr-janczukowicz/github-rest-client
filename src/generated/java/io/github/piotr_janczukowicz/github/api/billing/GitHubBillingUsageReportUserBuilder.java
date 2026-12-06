package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingUsageReportUserBuilder {

    private List<GitHubBillingUsageReportUserUsageItem> usageItems;

    private GitHubBillingUsageReportUserBuilder() {}

    public static GitHubBillingUsageReportUserBuilder builder() {
        return new GitHubBillingUsageReportUserBuilder();
    }

    public static GitHubBillingUsageReportUserBuilder builder(final GitHubBillingUsageReportUser from) {
        return new GitHubBillingUsageReportUserBuilder()
                .usageItems(from.usageItems());
    }

    public GitHubBillingUsageReportUserBuilder usageItems(final List<GitHubBillingUsageReportUserUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingUsageReportUser build() {
        return new GitHubBillingUsageReportUser(usageItems);
    }
}
