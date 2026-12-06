package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepoCodespacesSecretsPageBuilder {

    private int totalCount;
    private List<GitHubRepoCodespacesSecret> secrets;

    private GitHubRepoCodespacesSecretsPageBuilder() {}

    public static GitHubRepoCodespacesSecretsPageBuilder builder() {
        return new GitHubRepoCodespacesSecretsPageBuilder();
    }

    public static GitHubRepoCodespacesSecretsPageBuilder builder(final GitHubRepoCodespacesSecretsPage from) {
        return new GitHubRepoCodespacesSecretsPageBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubRepoCodespacesSecretsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRepoCodespacesSecretsPageBuilder secrets(final List<GitHubRepoCodespacesSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubRepoCodespacesSecretsPage build() {
        return new GitHubRepoCodespacesSecretsPage(totalCount, secrets);
    }
}
