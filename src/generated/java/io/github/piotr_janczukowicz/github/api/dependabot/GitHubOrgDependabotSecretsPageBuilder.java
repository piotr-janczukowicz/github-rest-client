package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrgDependabotSecretsPageBuilder {

    private int totalCount;
    private List<GitHubOrgDependabotSecret> secrets;

    private GitHubOrgDependabotSecretsPageBuilder() {}

    public static GitHubOrgDependabotSecretsPageBuilder builder() {
        return new GitHubOrgDependabotSecretsPageBuilder();
    }

    public static GitHubOrgDependabotSecretsPageBuilder builder(final GitHubOrgDependabotSecretsPage from) {
        return new GitHubOrgDependabotSecretsPageBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubOrgDependabotSecretsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrgDependabotSecretsPageBuilder secrets(final List<GitHubOrgDependabotSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubOrgDependabotSecretsPage build() {
        return new GitHubOrgDependabotSecretsPage(totalCount, secrets);
    }
}
