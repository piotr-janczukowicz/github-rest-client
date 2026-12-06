package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubOrganizationActionsVariableBuilder {

    private String name;
    private String value;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubOrganizationActionsVariableVisibility visibility;
    private String selectedRepositoriesUrl;

    private GitHubOrganizationActionsVariableBuilder() {}

    public static GitHubOrganizationActionsVariableBuilder builder() {
        return new GitHubOrganizationActionsVariableBuilder();
    }

    public static GitHubOrganizationActionsVariableBuilder builder(final GitHubOrganizationActionsVariable from) {
        return new GitHubOrganizationActionsVariableBuilder()
                .name(from.name())
                .value(from.value())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .visibility(from.visibility())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl());
    }

    public GitHubOrganizationActionsVariableBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrganizationActionsVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubOrganizationActionsVariableBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrganizationActionsVariableBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrganizationActionsVariableBuilder visibility(final GitHubOrganizationActionsVariableVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubOrganizationActionsVariableBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubOrganizationActionsVariable build() {
        return new GitHubOrganizationActionsVariable(name, value, createdAt, updatedAt, visibility, selectedRepositoriesUrl);
    }
}
