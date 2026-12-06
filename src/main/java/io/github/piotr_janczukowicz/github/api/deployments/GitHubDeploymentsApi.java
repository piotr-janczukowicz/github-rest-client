package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubDeploymentsApi {

    private final LazyValue<GitHubDeploymentApi> deployment;
    private final LazyValue<GitHubDeploymentsBranchPoliciesApi> branchPolicies;
    private final LazyValue<GitHubDeploymentsEnvironmentsApi> environments;
    private final LazyValue<GitHubDeploymentsProtectionRulesApi> protectionRules;
    private final LazyValue<GitHubDeploymentsStatusesApi> statuses;

    public GitHubDeploymentsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.deployment = new LazyValue<>(() -> new GitHubDeploymentApi(caller));
        this.branchPolicies = new LazyValue<>(() -> new GitHubDeploymentsBranchPoliciesApi(caller));
        this.environments = new LazyValue<>(() -> new GitHubDeploymentsEnvironmentsApi(caller));
        this.protectionRules = new LazyValue<>(() -> new GitHubDeploymentsProtectionRulesApi(caller));
        this.statuses = new LazyValue<>(() -> new GitHubDeploymentsStatusesApi(caller));
    }

    public GitHubDeploymentApi deployment() {
        return deployment.get();
    }

    public GitHubDeploymentsBranchPoliciesApi branchPolicies() {
        return branchPolicies.get();
    }

    public GitHubDeploymentsEnvironmentsApi environments() {
        return environments.get();
    }

    public GitHubDeploymentsProtectionRulesApi protectionRules() {
        return protectionRules.get();
    }

    public GitHubDeploymentsStatusesApi statuses() {
        return statuses.get();
    }
}
