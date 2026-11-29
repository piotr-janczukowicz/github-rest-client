package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubActionsApi {

    private final LazyValue<GitHubActionsArtifactsApi> artifacts;
    private final LazyValue<GitHubActionsCacheApi> cache;
    private final LazyValue<GitHubActionsConcurrencyGroupsApi> concurrencyGroups;
    private final LazyValue<GitHubActionsHostedRunnersApi> hostedRunners;
    private final LazyValue<GitHubActionsOidcApi> oidc;
    private final LazyValue<GitHubActionsPermissionsApi> permissions;
    private final LazyValue<GitHubActionsPoliciesApi> policies;
    private final LazyValue<GitHubActionsSecretsApi> secrets;
    private final LazyValue<GitHubActionsSelfHostedRunnerGroupsApi> selfHostedRunnerGroups;
    private final LazyValue<GitHubActionsSelfHostedRunnersApi> selfHostedRunners;
    private final LazyValue<GitHubActionsVariablesApi> variables;
    private final LazyValue<GitHubActionsWorkflowJobsApi> workflowJobs;
    private final LazyValue<GitHubActionsWorkflowRunsApi> workflowRuns;
    private final LazyValue<GitHubActionsWorkflowsApi> workflows;

    public GitHubActionsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.artifacts = new LazyValue<>(() -> new GitHubActionsArtifactsApi(caller));
        this.cache = new LazyValue<>(() -> new GitHubActionsCacheApi(caller));
        this.concurrencyGroups = new LazyValue<>(() -> new GitHubActionsConcurrencyGroupsApi(caller));
        this.hostedRunners = new LazyValue<>(() -> new GitHubActionsHostedRunnersApi(caller));
        this.oidc = new LazyValue<>(() -> new GitHubActionsOidcApi(caller));
        this.permissions = new LazyValue<>(() -> new GitHubActionsPermissionsApi(caller));
        this.policies = new LazyValue<>(() -> new GitHubActionsPoliciesApi(caller));
        this.secrets = new LazyValue<>(() -> new GitHubActionsSecretsApi(caller));
        this.selfHostedRunnerGroups = new LazyValue<>(() -> new GitHubActionsSelfHostedRunnerGroupsApi(caller));
        this.selfHostedRunners = new LazyValue<>(() -> new GitHubActionsSelfHostedRunnersApi(caller));
        this.variables = new LazyValue<>(() -> new GitHubActionsVariablesApi(caller));
        this.workflowJobs = new LazyValue<>(() -> new GitHubActionsWorkflowJobsApi(caller));
        this.workflowRuns = new LazyValue<>(() -> new GitHubActionsWorkflowRunsApi(caller));
        this.workflows = new LazyValue<>(() -> new GitHubActionsWorkflowsApi(caller));
    }

    public GitHubActionsArtifactsApi artifacts() {
        return artifacts.get();
    }

    public GitHubActionsCacheApi cache() {
        return cache.get();
    }

    public GitHubActionsConcurrencyGroupsApi concurrencyGroups() {
        return concurrencyGroups.get();
    }

    public GitHubActionsHostedRunnersApi hostedRunners() {
        return hostedRunners.get();
    }

    public GitHubActionsOidcApi oidc() {
        return oidc.get();
    }

    public GitHubActionsPermissionsApi permissions() {
        return permissions.get();
    }

    public GitHubActionsPoliciesApi policies() {
        return policies.get();
    }

    public GitHubActionsSecretsApi secrets() {
        return secrets.get();
    }

    public GitHubActionsSelfHostedRunnerGroupsApi selfHostedRunnerGroups() {
        return selfHostedRunnerGroups.get();
    }

    public GitHubActionsSelfHostedRunnersApi selfHostedRunners() {
        return selfHostedRunners.get();
    }

    public GitHubActionsVariablesApi variables() {
        return variables.get();
    }

    public GitHubActionsWorkflowJobsApi workflowJobs() {
        return workflowJobs.get();
    }

    public GitHubActionsWorkflowRunsApi workflowRuns() {
        return workflowRuns.get();
    }

    public GitHubActionsWorkflowsApi workflows() {
        return workflows.get();
    }
}
