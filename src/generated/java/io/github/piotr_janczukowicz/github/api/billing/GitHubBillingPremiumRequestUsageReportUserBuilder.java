package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingPremiumRequestUsageReportUserBuilder {

    private GitHubBillingPremiumRequestUsageReportUserTimePeriod timePeriod;
    private String user;
    private String product;
    private String model;
    private List<GitHubBillingPremiumRequestUsageReportUserUsageItem> usageItems;

    private GitHubBillingPremiumRequestUsageReportUserBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportUserBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportUserBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportUserBuilder builder(final GitHubBillingPremiumRequestUsageReportUser from) {
        return new GitHubBillingPremiumRequestUsageReportUserBuilder()
                .timePeriod(from.timePeriod())
                .user(from.user())
                .product(from.product())
                .model(from.model())
                .usageItems(from.usageItems());
    }

    public GitHubBillingPremiumRequestUsageReportUserBuilder timePeriod(final GitHubBillingPremiumRequestUsageReportUserTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUserBuilder usageItems(final List<GitHubBillingPremiumRequestUsageReportUserUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportUser build() {
        return new GitHubBillingPremiumRequestUsageReportUser(timePeriod, user, product, model, usageItems);
    }
}
