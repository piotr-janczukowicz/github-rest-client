package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsSecret;
import java.util.List;

@Generated
public final class GitHubRepoOrganizationSecretsPageBuilder {

    private int totalCount;
    private List<GitHubActionsSecret> secrets;

    private GitHubRepoOrganizationSecretsPageBuilder() {}

    public static GitHubRepoOrganizationSecretsPageBuilder builder() {
        return new GitHubRepoOrganizationSecretsPageBuilder();
    }

    public static GitHubRepoOrganizationSecretsPageBuilder builder(final GitHubRepoOrganizationSecretsPage from) {
        return new GitHubRepoOrganizationSecretsPageBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubRepoOrganizationSecretsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRepoOrganizationSecretsPageBuilder secrets(final List<GitHubActionsSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubRepoOrganizationSecretsPage build() {
        return new GitHubRepoOrganizationSecretsPage(totalCount, secrets);
    }
}
