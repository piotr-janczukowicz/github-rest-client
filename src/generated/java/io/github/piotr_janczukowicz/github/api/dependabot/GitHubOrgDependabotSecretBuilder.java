package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubOrgDependabotSecretBuilder {

    private String name;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubDependabotSecretVisibility visibility;
    private String selectedRepositoriesUrl;

    private GitHubOrgDependabotSecretBuilder() {}

    public static GitHubOrgDependabotSecretBuilder builder() {
        return new GitHubOrgDependabotSecretBuilder();
    }

    public static GitHubOrgDependabotSecretBuilder builder(final GitHubOrgDependabotSecret from) {
        return new GitHubOrgDependabotSecretBuilder()
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .visibility(from.visibility())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl());
    }

    public GitHubOrgDependabotSecretBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrgDependabotSecretBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrgDependabotSecretBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrgDependabotSecretBuilder visibility(final GitHubDependabotSecretVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubOrgDependabotSecretBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubOrgDependabotSecret build() {
        return new GitHubOrgDependabotSecret(name, createdAt, updatedAt, visibility, selectedRepositoriesUrl);
    }
}
