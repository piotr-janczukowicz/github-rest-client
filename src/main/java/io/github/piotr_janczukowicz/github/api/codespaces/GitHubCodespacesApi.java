package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubCodespacesApi {

    private final LazyValue<GitHubCodespaceApi> codespace;
    private final LazyValue<GitHubCodespacesOrganizationsApi> organizations;
    private final LazyValue<GitHubCodespacesOrganizationSecretsApi> organizationSecrets;
    private final LazyValue<GitHubCodespacesMachinesApi> machines;
    private final LazyValue<GitHubCodespacesRepositorySecretsApi> repositorySecrets;
    private final LazyValue<GitHubCodespacesSecretsApi> secrets;

    public GitHubCodespacesApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.codespace = new LazyValue<>(() -> new GitHubCodespaceApi(caller));
        this.organizations = new LazyValue<>(() -> new GitHubCodespacesOrganizationsApi(caller));
        this.organizationSecrets = new LazyValue<>(() -> new GitHubCodespacesOrganizationSecretsApi(caller));
        this.machines = new LazyValue<>(() -> new GitHubCodespacesMachinesApi(caller));
        this.repositorySecrets = new LazyValue<>(() -> new GitHubCodespacesRepositorySecretsApi(caller));
        this.secrets = new LazyValue<>(() -> new GitHubCodespacesSecretsApi(caller));
    }

    public GitHubCodespaceApi codespace() {
        return codespace.get();
    }

    public GitHubCodespacesOrganizationsApi organizations() {
        return organizations.get();
    }

    public GitHubCodespacesOrganizationSecretsApi organizationSecrets() {
        return organizationSecrets.get();
    }

    public GitHubCodespacesMachinesApi machines() {
        return machines.get();
    }

    public GitHubCodespacesRepositorySecretsApi repositorySecrets() {
        return repositorySecrets.get();
    }

    public GitHubCodespacesSecretsApi secrets() {
        return secrets.get();
    }
}
