package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingPremiumRequestUsageReportOrgBuilder {

    private GitHubBillingPremiumRequestUsageReportOrgTimePeriod timePeriod;
    private String organization;
    private String user;
    private String product;
    private String model;
    private List<GitHubBillingPremiumRequestUsageReportOrgUsageItem> usageItems;

    private GitHubBillingPremiumRequestUsageReportOrgBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportOrgBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportOrgBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportOrgBuilder builder(final GitHubBillingPremiumRequestUsageReportOrg from) {
        return new GitHubBillingPremiumRequestUsageReportOrgBuilder()
                .timePeriod(from.timePeriod())
                .organization(from.organization())
                .user(from.user())
                .product(from.product())
                .model(from.model())
                .usageItems(from.usageItems());
    }

    public GitHubBillingPremiumRequestUsageReportOrgBuilder timePeriod(final GitHubBillingPremiumRequestUsageReportOrgTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrgBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrgBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrgBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrgBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrgBuilder usageItems(final List<GitHubBillingPremiumRequestUsageReportOrgUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportOrg build() {
        return new GitHubBillingPremiumRequestUsageReportOrg(timePeriod, organization, user, product, model, usageItems);
    }
}
