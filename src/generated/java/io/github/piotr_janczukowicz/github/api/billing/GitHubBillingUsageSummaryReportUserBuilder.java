package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBillingUsageSummaryReportUserBuilder {

    private GitHubBillingUsageSummaryReportUserTimePeriod timePeriod;
    private String user;
    private String repository;
    private String product;
    private String sku;
    private List<GitHubBillingUsageSummaryReportUserUsageItem> usageItems;

    private GitHubBillingUsageSummaryReportUserBuilder() {}

    public static GitHubBillingUsageSummaryReportUserBuilder builder() {
        return new GitHubBillingUsageSummaryReportUserBuilder();
    }

    public static GitHubBillingUsageSummaryReportUserBuilder builder(final GitHubBillingUsageSummaryReportUser from) {
        return new GitHubBillingUsageSummaryReportUserBuilder()
                .timePeriod(from.timePeriod())
                .user(from.user())
                .repository(from.repository())
                .product(from.product())
                .sku(from.sku())
                .usageItems(from.usageItems());
    }

    public GitHubBillingUsageSummaryReportUserBuilder timePeriod(final GitHubBillingUsageSummaryReportUserTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubBillingUsageSummaryReportUserBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubBillingUsageSummaryReportUserBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubBillingUsageSummaryReportUserBuilder product(final String product) {
        this.product = product;
        return this;
    }

    public GitHubBillingUsageSummaryReportUserBuilder sku(final String sku) {
        this.sku = sku;
        return this;
    }

    public GitHubBillingUsageSummaryReportUserBuilder usageItems(final List<GitHubBillingUsageSummaryReportUserUsageItem> usageItems) {
        this.usageItems = usageItems;
        return this;
    }

    public GitHubBillingUsageSummaryReportUser build() {
        return new GitHubBillingUsageSummaryReportUser(timePeriod, user, repository, product, sku, usageItems);
    }
}
