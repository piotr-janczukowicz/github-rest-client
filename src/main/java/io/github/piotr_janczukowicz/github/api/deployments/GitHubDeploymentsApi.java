package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubDeploymentsApi {

    private final LazyValue<GitHubDeploymentApi> deployment;
    private final LazyValue<GitHubDeploymentsStatusesApi> statuses;
    private final LazyValue<GitHubDeploymentsEnvironmentsApi> environments;
    private final LazyValue<GitHubDeploymentsBranchPoliciesApi> branchPolicies;
    private final LazyValue<GitHubDeploymentsProtectionRulesApi> protectionRules;

    public GitHubDeploymentsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.deployment = new LazyValue<>(() -> new GitHubDeploymentApi(caller));
        this.statuses = new LazyValue<>(() -> new GitHubDeploymentsStatusesApi(caller));
        this.environments = new LazyValue<>(() -> new GitHubDeploymentsEnvironmentsApi(caller));
        this.branchPolicies = new LazyValue<>(() -> new GitHubDeploymentsBranchPoliciesApi(caller));
        this.protectionRules = new LazyValue<>(() -> new GitHubDeploymentsProtectionRulesApi(caller));
    }

    public GitHubDeploymentApi deployment() {
        return deployment.get();
    }

    public GitHubDeploymentsStatusesApi statuses() {
        return statuses.get();
    }

    public GitHubDeploymentsEnvironmentsApi environments() {
        return environments.get();
    }

    public GitHubDeploymentsBranchPoliciesApi branchPolicies() {
        return branchPolicies.get();
    }

    public GitHubDeploymentsProtectionRulesApi protectionRules() {
        return protectionRules.get();
    }
}
