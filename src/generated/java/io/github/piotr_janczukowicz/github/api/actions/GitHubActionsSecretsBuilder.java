package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsSecret;
import java.util.List;

@Generated
public final class GitHubActionsSecretsBuilder {

    private int totalCount;
    private List<GitHubActionsSecret> secrets;

    private GitHubActionsSecretsBuilder() {}

    public static GitHubActionsSecretsBuilder builder() {
        return new GitHubActionsSecretsBuilder();
    }

    public static GitHubActionsSecretsBuilder builder(final GitHubActionsSecrets from) {
        return new GitHubActionsSecretsBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubActionsSecretsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsSecretsBuilder secrets(final List<GitHubActionsSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubActionsSecrets build() {
        return new GitHubActionsSecrets(totalCount, secrets);
    }
}
