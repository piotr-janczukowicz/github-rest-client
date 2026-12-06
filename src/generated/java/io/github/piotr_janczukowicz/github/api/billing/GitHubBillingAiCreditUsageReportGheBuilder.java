package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingAiCreditUsageReportGheBuilder {

    private GitHubBillingAiCreditUsageReportGheTimePeriod timePeriod;
    private String enterprise;
    private String user;
    private String organization;
    private String product;
    private String model;
    private GitHubBillingAiCreditUsageReportGheCostCenter costCenter;
    private List<GitHubBillingAiCreditUsageReportGheUsageItem> usageItems;

    private GitHubBillingAiCreditUsageReportGheBuilder() {}

    public static GitHubBillingAiCreditUsageReportGheBuilder builder() {
        return new GitHubBillingAiCreditUsageReportGheBuilder();
    }

    public static GitHubBillingAiCreditUsageReportGheBuilder builder(final GitHubBillingAiCreditUsageReportGhe from) {
        return new GitHubBillingAiCreditUsageReportGheBuilder()
                .timePeriod(from.timePeriod())
                .enterprise(from.enterprise())
                .user(from.user())
                .organization(from.organization())
                .product(from.product())
                .model(from.model())
                .costCenter(from.costCenter())
                .usageItems(from.usageItems());
    }

    public GitHubBillingAiCreditUsageReportGheBuilder timePeriod(final GitHubBillingAiCreditUsageReportGheTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheBuilder enterprise(final String enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheBuilder costCenter(final GitHubBillingAiCreditUsageReportGheCostCenter costCenter) {
        this.costCenter = costCenter;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGheBuilder usageItems(final List<GitHubBillingAiCreditUsageReportGheUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingAiCreditUsageReportGhe build() {
        return new GitHubBillingAiCreditUsageReportGhe(timePeriod, enterprise, user, organization, product, model, costCenter, usageItems);
    }
}
