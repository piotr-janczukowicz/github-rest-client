package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsSecret;
import java.util.List;

@Generated
public final class GitHubOrganizationActionsSecretsBuilder {

    private int totalCount;
    private List<GitHubOrganizationActionsSecret> secrets;

    private GitHubOrganizationActionsSecretsBuilder() {}

    public static GitHubOrganizationActionsSecretsBuilder builder() {
        return new GitHubOrganizationActionsSecretsBuilder();
    }

    public static GitHubOrganizationActionsSecretsBuilder builder(final GitHubOrganizationActionsSecrets from) {
        return new GitHubOrganizationActionsSecretsBuilder()
                .totalCount(from.totalCount())
                .secrets(from.secrets());
    }

    public GitHubOrganizationActionsSecretsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrganizationActionsSecretsBuilder secrets(final List<GitHubOrganizationActionsSecret> secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubOrganizationActionsSecrets build() {
        return new GitHubOrganizationActionsSecrets(totalCount, secrets);
    }
}
