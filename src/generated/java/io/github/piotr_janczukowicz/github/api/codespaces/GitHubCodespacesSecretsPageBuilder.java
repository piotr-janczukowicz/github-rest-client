package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodespacesSecretsPageBuilder {

    private int totalCount;
    private List<GitHubCodespacesSecret> secrets;

    private GitHubCodespacesSecretsPageBuilder() {}

    public static GitHubCodespacesSecretsPageBuilder builder() {
        return new GitHubCodespacesSecretsPageBuilder();
    }

    public static GitHubCodespacesSecretsPageBuilder builder(final GitHubCodespacesSecretsPage from) {
        return new GitHubCodespacesSecretsPageBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubCodespacesSecretsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCodespacesSecretsPageBuilder secrets(final List<GitHubCodespacesSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubCodespacesSecretsPage build() {
        return new GitHubCodespacesSecretsPage(totalCount, secrets);
    }
}
