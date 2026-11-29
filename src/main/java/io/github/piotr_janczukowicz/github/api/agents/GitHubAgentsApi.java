package io.github.piotr_janczukowicz.github.api.agents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubAgentsApi {

    private final LazyValue<GitHubAgentsSecretsApi> secrets;
    private final LazyValue<GitHubAgentsVariablesApi> variables;

    public GitHubAgentsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.secrets = new LazyValue<>(() -> new GitHubAgentsSecretsApi(caller));
        this.variables = new LazyValue<>(() -> new GitHubAgentsVariablesApi(caller));
    }

    public GitHubAgentsSecretsApi secrets() {
        return secrets.get();
    }

    public GitHubAgentsVariablesApi variables() {
        return variables.get();
    }
}
