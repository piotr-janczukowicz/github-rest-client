package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubBillingApi {

    private final LazyValue<GitHubBillingBudgetsApi> budgets;
    private final LazyValue<GitHubBillingUsageApi> usage;
    private final LazyValue<GitHubBillingCostCentersApi> costCenters;
    private final LazyValue<GitHubBillingUsageReportsApi> usageReports;
    private final LazyValue<GitHubBillingBillingApi> billing;

    public GitHubBillingApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.budgets = new LazyValue<>(() -> new GitHubBillingBudgetsApi(caller));
        this.usage = new LazyValue<>(() -> new GitHubBillingUsageApi(caller));
        this.costCenters = new LazyValue<>(() -> new GitHubBillingCostCentersApi(caller));
        this.usageReports = new LazyValue<>(() -> new GitHubBillingUsageReportsApi(caller));
        this.billing = new LazyValue<>(() -> new GitHubBillingBillingApi(caller));
    }

    public GitHubBillingBudgetsApi budgets() {
        return budgets.get();
    }

    public GitHubBillingUsageApi usage() {
        return usage.get();
    }

    public GitHubBillingCostCentersApi costCenters() {
        return costCenters.get();
    }

    public GitHubBillingUsageReportsApi usageReports() {
        return usageReports.get();
    }

    public GitHubBillingBillingApi billing() {
        return billing.get();
    }
}
