package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubCodeScanningApi {

    private final LazyValue<GitHubCodeScanningCodeScanningApi> codeScanning;
    private final LazyValue<GitHubCodeScanningAlertDismissalRequestsApi> alertDismissalRequests;

    public GitHubCodeScanningApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.codeScanning = new LazyValue<>(() -> new GitHubCodeScanningCodeScanningApi(caller));
        this.alertDismissalRequests = new LazyValue<>(() -> new GitHubCodeScanningAlertDismissalRequestsApi(caller));
    }

    public GitHubCodeScanningCodeScanningApi codeScanning() {
        return codeScanning.get();
    }

    public GitHubCodeScanningAlertDismissalRequestsApi alertDismissalRequests() {
        return alertDismissalRequests.get();
    }
}
