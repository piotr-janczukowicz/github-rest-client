package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubOrganizationRoleBuilder {

    private long id;
    private String name;
    private String description;
    private GitHubOrganizationRoleBaseRole baseRole;
    private GitHubOrganizationRoleSource source;
    private List<String> permissions;
    private GitHubSimpleUser organization;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubOrganizationRoleBuilder() {}

    public static GitHubOrganizationRoleBuilder builder() {
        return new GitHubOrganizationRoleBuilder();
    }

    public static GitHubOrganizationRoleBuilder builder(final GitHubOrganizationRole from) {
        return new GitHubOrganizationRoleBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .baseRole(from.baseRole())
                .source(from.source())
                .permissions(from.permissions())
                .organization(from.organization())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubOrganizationRoleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrganizationRoleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrganizationRoleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubOrganizationRoleBuilder baseRole(final GitHubOrganizationRoleBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubOrganizationRoleBuilder source(final GitHubOrganizationRoleSource source) {
        this.source = source;
        return this;
    }

    public GitHubOrganizationRoleBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubOrganizationRoleBuilder organization(final GitHubSimpleUser organization) {
        this.organization = organization;
        return this;
    }

    public GitHubOrganizationRoleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrganizationRoleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrganizationRole build() {
        return new GitHubOrganizationRole(id, name, description, baseRole, source, permissions, organization, createdAt, updatedAt);
    }
}
