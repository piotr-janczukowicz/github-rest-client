package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodespacesOrgSecretBuilder {

    private String name;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubCodespacesSecretVisibility visibility;
    private String selectedRepositoriesUrl;

    private GitHubCodespacesOrgSecretBuilder() {}

    public static GitHubCodespacesOrgSecretBuilder builder() {
        return new GitHubCodespacesOrgSecretBuilder();
    }

    public static GitHubCodespacesOrgSecretBuilder builder(final GitHubCodespacesOrgSecret from) {
        return new GitHubCodespacesOrgSecretBuilder()
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .visibility(from.visibility())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl());
    }

    public GitHubCodespacesOrgSecretBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodespacesOrgSecretBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodespacesOrgSecretBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodespacesOrgSecretBuilder visibility(final GitHubCodespacesSecretVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCodespacesOrgSecretBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubCodespacesOrgSecret build() {
        return new GitHubCodespacesOrgSecret(name, createdAt, updatedAt, visibility, selectedRepositoriesUrl);
    }
}
