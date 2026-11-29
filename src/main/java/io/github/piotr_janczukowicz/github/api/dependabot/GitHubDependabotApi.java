package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubDependabotApi {

    private final LazyValue<GitHubDependabotAlertDismissalRequestsApi> alertDismissalRequests;
    private final LazyValue<GitHubDependabotAlertsApi> alerts;
    private final LazyValue<GitHubDependabotRepositoryAccessApi> repositoryAccess;
    private final LazyValue<GitHubDependabotRunnerSettingsApi> runnerSettings;
    private final LazyValue<GitHubDependabotSecretsApi> secrets;

    public GitHubDependabotApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.alertDismissalRequests = new LazyValue<>(() -> new GitHubDependabotAlertDismissalRequestsApi(caller));
        this.alerts = new LazyValue<>(() -> new GitHubDependabotAlertsApi(caller));
        this.repositoryAccess = new LazyValue<>(() -> new GitHubDependabotRepositoryAccessApi(caller));
        this.runnerSettings = new LazyValue<>(() -> new GitHubDependabotRunnerSettingsApi(caller));
        this.secrets = new LazyValue<>(() -> new GitHubDependabotSecretsApi(caller));
    }

    public GitHubDependabotAlertDismissalRequestsApi alertDismissalRequests() {
        return alertDismissalRequests.get();
    }

    public GitHubDependabotAlertsApi alerts() {
        return alerts.get();
    }

    public GitHubDependabotRepositoryAccessApi repositoryAccess() {
        return repositoryAccess.get();
    }

    public GitHubDependabotRunnerSettingsApi runnerSettings() {
        return runnerSettings.get();
    }

    public GitHubDependabotSecretsApi secrets() {
        return secrets.get();
    }
}
