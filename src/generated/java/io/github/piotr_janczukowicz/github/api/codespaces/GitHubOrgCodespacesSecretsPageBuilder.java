package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrgCodespacesSecretsPageBuilder {

    private int totalCount;
    private List<GitHubCodespacesOrgSecret> secrets;

    private GitHubOrgCodespacesSecretsPageBuilder() {}

    public static GitHubOrgCodespacesSecretsPageBuilder builder() {
        return new GitHubOrgCodespacesSecretsPageBuilder();
    }

    public static GitHubOrgCodespacesSecretsPageBuilder builder(final GitHubOrgCodespacesSecretsPage from) {
        return new GitHubOrgCodespacesSecretsPageBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubOrgCodespacesSecretsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrgCodespacesSecretsPageBuilder secrets(final List<GitHubCodespacesOrgSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubOrgCodespacesSecretsPage build() {
        return new GitHubOrgCodespacesSecretsPage(totalCount, secrets);
    }
}
