package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubSecretScanningApi {

    private final LazyValue<GitHubSecretScanningAlertsApi> alerts;
    private final LazyValue<GitHubSecretScanningCustomPatternsApi> customPatterns;
    private final LazyValue<GitHubSecretScanningPushProtectionApi> pushProtection;
    private final LazyValue<GitHubSecretScanningDelegatedBypassApi> delegatedBypass;
    private final LazyValue<GitHubSecretScanningAlertDismissalRequestsApi> alertDismissalRequests;

    public GitHubSecretScanningApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.alerts = new LazyValue<>(() -> new GitHubSecretScanningAlertsApi(caller));
        this.customPatterns = new LazyValue<>(() -> new GitHubSecretScanningCustomPatternsApi(caller));
        this.pushProtection = new LazyValue<>(() -> new GitHubSecretScanningPushProtectionApi(caller));
        this.delegatedBypass = new LazyValue<>(() -> new GitHubSecretScanningDelegatedBypassApi(caller));
        this.alertDismissalRequests = new LazyValue<>(() -> new GitHubSecretScanningAlertDismissalRequestsApi(caller));
    }

    public GitHubSecretScanningAlertsApi alerts() {
        return alerts.get();
    }

    public GitHubSecretScanningCustomPatternsApi customPatterns() {
        return customPatterns.get();
    }

    public GitHubSecretScanningPushProtectionApi pushProtection() {
        return pushProtection.get();
    }

    public GitHubSecretScanningDelegatedBypassApi delegatedBypass() {
        return delegatedBypass.get();
    }

    public GitHubSecretScanningAlertDismissalRequestsApi alertDismissalRequests() {
        return alertDismissalRequests.get();
    }
}
