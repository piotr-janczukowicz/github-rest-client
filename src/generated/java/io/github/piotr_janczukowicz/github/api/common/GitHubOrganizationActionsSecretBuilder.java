package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubOrganizationActionsSecretBuilder {

    private String name;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubOrganizationActionsSecretVisibility visibility;
    private String selectedRepositoriesUrl;

    private GitHubOrganizationActionsSecretBuilder() {}

    public static GitHubOrganizationActionsSecretBuilder builder() {
        return new GitHubOrganizationActionsSecretBuilder();
    }

    public static GitHubOrganizationActionsSecretBuilder builder(final GitHubOrganizationActionsSecret from) {
        return new GitHubOrganizationActionsSecretBuilder()
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .visibility(from.visibility())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl());
    }

    public GitHubOrganizationActionsSecretBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrganizationActionsSecretBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrganizationActionsSecretBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrganizationActionsSecretBuilder visibility(final GitHubOrganizationActionsSecretVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubOrganizationActionsSecretBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubOrganizationActionsSecret build() {
        return new GitHubOrganizationActionsSecret(name, createdAt, updatedAt, visibility, selectedRepositoriesUrl);
    }
}
