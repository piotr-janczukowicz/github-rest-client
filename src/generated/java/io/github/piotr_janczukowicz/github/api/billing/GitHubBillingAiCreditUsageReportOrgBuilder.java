package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingAiCreditUsageReportOrgBuilder {

    private GitHubBillingAiCreditUsageReportOrgTimePeriod timePeriod;
    private String organization;
    private String user;
    private String product;
    private String model;
    private List<GitHubBillingAiCreditUsageReportOrgUsageItem> usageItems;

    private GitHubBillingAiCreditUsageReportOrgBuilder() {}

    public static GitHubBillingAiCreditUsageReportOrgBuilder builder() {
        return new GitHubBillingAiCreditUsageReportOrgBuilder();
    }

    public static GitHubBillingAiCreditUsageReportOrgBuilder builder(final GitHubBillingAiCreditUsageReportOrg from) {
        return new GitHubBillingAiCreditUsageReportOrgBuilder()
                .timePeriod(from.timePeriod())
                .organization(from.organization())
                .user(from.user())
                .product(from.product())
                .model(from.model())
                .usageItems(from.usageItems());
    }

    public GitHubBillingAiCreditUsageReportOrgBuilder timePeriod(final GitHubBillingAiCreditUsageReportOrgTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrgBuilder usageItems(final List<GitHubBillingAiCreditUsageReportOrgUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingAiCreditUsageReportOrg build() {
        return new GitHubBillingAiCreditUsageReportOrg(timePeriod, organization, user, product, model, usageItems);
    }
}
