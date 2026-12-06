package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDependabotSecretsPageBuilder {

    private int totalCount;
    private List<GitHubDependabotSecret> secrets;

    private GitHubDependabotSecretsPageBuilder() {}

    public static GitHubDependabotSecretsPageBuilder builder() {
        return new GitHubDependabotSecretsPageBuilder();
    }

    public static GitHubDependabotSecretsPageBuilder builder(final GitHubDependabotSecretsPage from) {
        return new GitHubDependabotSecretsPageBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubDependabotSecretsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubDependabotSecretsPageBuilder secrets(final List<GitHubDependabotSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubDependabotSecretsPage build() {
        return new GitHubDependabotSecretsPage(totalCount, secrets);
    }
}
