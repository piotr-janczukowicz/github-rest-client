package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsSecret;
import java.util.List;

@Generated
public final class GitHubActionsSecretsPageBuilder {

    private int totalCount;
    private List<GitHubActionsSecret> secrets;

    private GitHubActionsSecretsPageBuilder() {}

    public static GitHubActionsSecretsPageBuilder builder() {
        return new GitHubActionsSecretsPageBuilder();
    }

    public static GitHubActionsSecretsPageBuilder builder(final GitHubActionsSecretsPage from) {
        return new GitHubActionsSecretsPageBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubActionsSecretsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsSecretsPageBuilder secrets(final List<GitHubActionsSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubActionsSecretsPage build() {
        return new GitHubActionsSecretsPage(totalCount, secrets);
    }
}
