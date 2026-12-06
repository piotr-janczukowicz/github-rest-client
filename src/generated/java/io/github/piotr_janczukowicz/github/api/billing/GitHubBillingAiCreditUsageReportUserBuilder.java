package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingAiCreditUsageReportUserBuilder {

    private GitHubBillingAiCreditUsageReportUserTimePeriod timePeriod;
    private String user;
    private String product;
    private String model;
    private List<GitHubBillingAiCreditUsageReportUserUsageItem> usageItems;

    private GitHubBillingAiCreditUsageReportUserBuilder() {}

    public static GitHubBillingAiCreditUsageReportUserBuilder builder() {
        return new GitHubBillingAiCreditUsageReportUserBuilder();
    }

    public static GitHubBillingAiCreditUsageReportUserBuilder builder(final GitHubBillingAiCreditUsageReportUser from) {
        return new GitHubBillingAiCreditUsageReportUserBuilder()
                .timePeriod(from.timePeriod())
                .user(from.user())
                .product(from.product())
                .model(from.model())
                .usageItems(from.usageItems());
    }

    public GitHubBillingAiCreditUsageReportUserBuilder timePeriod(final GitHubBillingAiCreditUsageReportUserTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUserBuilder usageItems(final List<GitHubBillingAiCreditUsageReportUserUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingAiCreditUsageReportUser build() {
        return new GitHubBillingAiCreditUsageReportUser(timePeriod, user, product, model, usageItems);
    }
}
