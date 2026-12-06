package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsSecret;
import java.util.List;

@Generated
public final class GitHubOrgActionsSecretsPageBuilder {

    private int totalCount;
    private List<GitHubOrganizationActionsSecret> secrets;

    private GitHubOrgActionsSecretsPageBuilder() {}

    public static GitHubOrgActionsSecretsPageBuilder builder() {
        return new GitHubOrgActionsSecretsPageBuilder();
    }

    public static GitHubOrgActionsSecretsPageBuilder builder(final GitHubOrgActionsSecretsPage from) {
        return new GitHubOrgActionsSecretsPageBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubOrgActionsSecretsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrgActionsSecretsPageBuilder secrets(final List<GitHubOrganizationActionsSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubOrgActionsSecretsPage build() {
        return new GitHubOrgActionsSecretsPage(totalCount, secrets);
    }
}
