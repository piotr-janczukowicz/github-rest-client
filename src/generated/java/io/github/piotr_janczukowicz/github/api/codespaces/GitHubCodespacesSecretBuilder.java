package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodespacesSecretBuilder {

    private String name;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubCodespacesSecretVisibility visibility;
    private String selectedRepositoriesUrl;

    private GitHubCodespacesSecretBuilder() {}

    public static GitHubCodespacesSecretBuilder builder() {
        return new GitHubCodespacesSecretBuilder();
    }

    public static GitHubCodespacesSecretBuilder builder(final GitHubCodespacesSecret from) {
        return new GitHubCodespacesSecretBuilder()
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .visibility(from.visibility())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl());
    }

    public GitHubCodespacesSecretBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodespacesSecretBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodespacesSecretBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodespacesSecretBuilder visibility(final GitHubCodespacesSecretVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCodespacesSecretBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubCodespacesSecret build() {
        return new GitHubCodespacesSecret(name, createdAt, updatedAt, visibility, selectedRepositoriesUrl);
    }
}
