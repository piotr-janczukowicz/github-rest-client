package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubCodeScanningApi {

    private final LazyValue<GitHubCodeScanningAlertsApi> alerts;
    private final LazyValue<GitHubCodeScanningAlertDismissalRequestsApi> alertDismissalRequests;

    public GitHubCodeScanningApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.alerts = new LazyValue<>(() -> new GitHubCodeScanningAlertsApi(caller));
        this.alertDismissalRequests = new LazyValue<>(() -> new GitHubCodeScanningAlertDismissalRequestsApi(caller));
    }

    public GitHubCodeScanningAlertsApi alerts() {
        return alerts.get();
    }

    public GitHubCodeScanningAlertDismissalRequestsApi alertDismissalRequests() {
        return alertDismissalRequests.get();
    }
}
