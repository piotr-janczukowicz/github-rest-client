package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubBillingApi {

    private final LazyValue<GitHubBillingAdvancedSecurityApi> advancedSecurity;
    private final LazyValue<GitHubBillingBudgetsApi> budgets;
    private final LazyValue<GitHubBillingCostCentersApi> costCenters;
    private final LazyValue<GitHubBillingUsageApi> usage;
    private final LazyValue<GitHubBillingUsageReportsApi> usageReports;

    public GitHubBillingApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.advancedSecurity = new LazyValue<>(() -> new GitHubBillingAdvancedSecurityApi(caller));
        this.budgets = new LazyValue<>(() -> new GitHubBillingBudgetsApi(caller));
        this.costCenters = new LazyValue<>(() -> new GitHubBillingCostCentersApi(caller));
        this.usage = new LazyValue<>(() -> new GitHubBillingUsageApi(caller));
        this.usageReports = new LazyValue<>(() -> new GitHubBillingUsageReportsApi(caller));
    }

    public GitHubBillingAdvancedSecurityApi advancedSecurity() {
        return advancedSecurity.get();
    }

    public GitHubBillingBudgetsApi budgets() {
        return budgets.get();
    }

    public GitHubBillingCostCentersApi costCenters() {
        return costCenters.get();
    }

    public GitHubBillingUsageApi usage() {
        return usage.get();
    }

    public GitHubBillingUsageReportsApi usageReports() {
        return usageReports.get();
    }
}
