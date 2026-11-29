package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubSecurityAdvisoriesApi {

    private final LazyValue<GitHubSecurityAdvisoriesGlobalAdvisoriesApi> globalAdvisories;
    private final LazyValue<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi> repositoryAdvisories;

    public GitHubSecurityAdvisoriesApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.globalAdvisories = new LazyValue<>(() -> new GitHubSecurityAdvisoriesGlobalAdvisoriesApi(caller));
        this.repositoryAdvisories = new LazyValue<>(() -> new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(caller));
    }

    public GitHubSecurityAdvisoriesGlobalAdvisoriesApi globalAdvisories() {
        return globalAdvisories.get();
    }

    public GitHubSecurityAdvisoriesRepositoryAdvisoriesApi repositoryAdvisories() {
        return repositoryAdvisories.get();
    }
}
