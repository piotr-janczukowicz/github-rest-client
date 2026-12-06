package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodespacesPermissionsCheckForDevcontainerBuilder {

    private boolean accepted;

    private GitHubCodespacesPermissionsCheckForDevcontainerBuilder() {}

    public static GitHubCodespacesPermissionsCheckForDevcontainerBuilder builder() {
        return new GitHubCodespacesPermissionsCheckForDevcontainerBuilder();
    }

    public static GitHubCodespacesPermissionsCheckForDevcontainerBuilder builder(final GitHubCodespacesPermissionsCheckForDevcontainer from) {
        return new GitHubCodespacesPermissionsCheckForDevcontainerBuilder()
                .accepted(from.accepted());
    }

    public GitHubCodespacesPermissionsCheckForDevcontainerBuilder accepted(final boolean accepted) {
        this.accepted = accepted;
        return this;
    }

    public GitHubCodespacesPermissionsCheckForDevcontainer build() {
        return new GitHubCodespacesPermissionsCheckForDevcontainer(accepted);
    }
}
