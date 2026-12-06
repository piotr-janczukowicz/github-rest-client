package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckPermissionsForDevcontainerFilterBuilder {

    private String ref;
    private String devcontainerPath;

    private GitHubCheckPermissionsForDevcontainerFilterBuilder() {}

    public static GitHubCheckPermissionsForDevcontainerFilterBuilder builder() {
        return new GitHubCheckPermissionsForDevcontainerFilterBuilder();
    }

    public static GitHubCheckPermissionsForDevcontainerFilterBuilder builder(final GitHubCheckPermissionsForDevcontainerFilter from) {
        return new GitHubCheckPermissionsForDevcontainerFilterBuilder()
                .ref(from.ref())
                .devcontainerPath(from.devcontainerPath());
    }

    public GitHubCheckPermissionsForDevcontainerFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCheckPermissionsForDevcontainerFilterBuilder devcontainerPath(final String devcontainerPath) {
        this.devcontainerPath = devcontainerPath;
        return this;
    }

    public GitHubCheckPermissionsForDevcontainerFilter build() {
        return new GitHubCheckPermissionsForDevcontainerFilter(ref, devcontainerPath);
    }
}
