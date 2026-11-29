package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubRepositoriesApi {

    private final LazyValue<GitHubRepositoryApi> repository;
    private final LazyValue<GitHubRepositoriesForksApi> forks;
    private final LazyValue<GitHubRepositoriesIssueTypesApi> issueTypes;
    private final LazyValue<GitHubRepositoriesPlanningStatusesApi> planningStatuses;
    private final LazyValue<GitHubRepositoriesAutolinksApi> autolinks;
    private final LazyValue<GitHubRepositoriesContentsApi> contents;
    private final LazyValue<GitHubRepositoriesWebhooksApi> webhooks;
    private final LazyValue<GitHubRepositoriesRulesApi> rules;
    private final LazyValue<GitHubRepositoriesRuleSuitesApi> ruleSuites;
    private final LazyValue<GitHubRepositoriesAttestationsApi> attestations;
    private final LazyValue<GitHubRepositoriesCustomPropertiesApi> customProperties;
    private final LazyValue<GitHubRepositoriesBypassRequestsApi> bypassRequests;
    private final LazyValue<GitHubRepositoriesLfsApi> lfs;

    public GitHubRepositoriesApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.repository = new LazyValue<>(() -> new GitHubRepositoryApi(caller));
        this.forks = new LazyValue<>(() -> new GitHubRepositoriesForksApi(caller));
        this.issueTypes = new LazyValue<>(() -> new GitHubRepositoriesIssueTypesApi(caller));
        this.planningStatuses = new LazyValue<>(() -> new GitHubRepositoriesPlanningStatusesApi(caller));
        this.autolinks = new LazyValue<>(() -> new GitHubRepositoriesAutolinksApi(caller));
        this.contents = new LazyValue<>(() -> new GitHubRepositoriesContentsApi(caller));
        this.webhooks = new LazyValue<>(() -> new GitHubRepositoriesWebhooksApi(caller));
        this.rules = new LazyValue<>(() -> new GitHubRepositoriesRulesApi(caller));
        this.ruleSuites = new LazyValue<>(() -> new GitHubRepositoriesRuleSuitesApi(caller));
        this.attestations = new LazyValue<>(() -> new GitHubRepositoriesAttestationsApi(caller));
        this.customProperties = new LazyValue<>(() -> new GitHubRepositoriesCustomPropertiesApi(caller));
        this.bypassRequests = new LazyValue<>(() -> new GitHubRepositoriesBypassRequestsApi(caller));
        this.lfs = new LazyValue<>(() -> new GitHubRepositoriesLfsApi(caller));
    }

    public GitHubRepositoryApi repository() {
        return repository.get();
    }

    public GitHubRepositoriesForksApi forks() {
        return forks.get();
    }

    public GitHubRepositoriesIssueTypesApi issueTypes() {
        return issueTypes.get();
    }

    public GitHubRepositoriesPlanningStatusesApi planningStatuses() {
        return planningStatuses.get();
    }

    public GitHubRepositoriesAutolinksApi autolinks() {
        return autolinks.get();
    }

    public GitHubRepositoriesContentsApi contents() {
        return contents.get();
    }

    public GitHubRepositoriesWebhooksApi webhooks() {
        return webhooks.get();
    }

    public GitHubRepositoriesRulesApi rules() {
        return rules.get();
    }

    public GitHubRepositoriesRuleSuitesApi ruleSuites() {
        return ruleSuites.get();
    }

    public GitHubRepositoriesAttestationsApi attestations() {
        return attestations.get();
    }

    public GitHubRepositoriesCustomPropertiesApi customProperties() {
        return customProperties.get();
    }

    public GitHubRepositoriesBypassRequestsApi bypassRequests() {
        return bypassRequests.get();
    }

    public GitHubRepositoriesLfsApi lfs() {
        return lfs.get();
    }
}
