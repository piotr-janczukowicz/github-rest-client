package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingPremiumRequestUsageReportGheBuilder {

    private GitHubBillingPremiumRequestUsageReportGheTimePeriod timePeriod;
    private String enterprise;
    private String user;
    private String organization;
    private String product;
    private String model;
    private GitHubBillingPremiumRequestUsageReportGheCostCenter costCenter;
    private List<GitHubBillingPremiumRequestUsageReportGheUsageItem> usageItems;

    private GitHubBillingPremiumRequestUsageReportGheBuilder() {}

    public static GitHubBillingPremiumRequestUsageReportGheBuilder builder() {
        return new GitHubBillingPremiumRequestUsageReportGheBuilder();
    }

    public static GitHubBillingPremiumRequestUsageReportGheBuilder builder(final GitHubBillingPremiumRequestUsageReportGhe from) {
        return new GitHubBillingPremiumRequestUsageReportGheBuilder()
                .timePeriod(from.timePeriod())
                .enterprise(from.enterprise())
                .user(from.user())
                .organization(from.organization())
                .product(from.product())
                .model(from.model())
                .costCenter(from.costCenter())
                .usageItems(from.usageItems());
    }

    public GitHubBillingPremiumRequestUsageReportGheBuilder timePeriod(final GitHubBillingPremiumRequestUsageReportGheTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheBuilder enterprise(final String enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheBuilder costCenter(final GitHubBillingPremiumRequestUsageReportGheCostCenter costCenter) {
        this.costCenter = costCenter;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGheBuilder usageItems(final List<GitHubBillingPremiumRequestUsageReportGheUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingPremiumRequestUsageReportGhe build() {
        return new GitHubBillingPremiumRequestUsageReportGhe(timePeriod, enterprise, user, organization, product, model, costCenter, usageItems);
    }
}
