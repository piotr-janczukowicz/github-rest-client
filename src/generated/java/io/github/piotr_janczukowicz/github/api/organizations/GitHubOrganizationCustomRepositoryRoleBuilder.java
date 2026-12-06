package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubOrganizationCustomRepositoryRoleBuilder {

    private long id;
    private String name;
    private String description;
    private GitHubOrganizationCustomRepositoryRoleBaseRole baseRole;
    private List<String> permissions;
    private GitHubSimpleUser organization;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubOrganizationCustomRepositoryRoleBuilder() {}

    public static GitHubOrganizationCustomRepositoryRoleBuilder builder() {
        return new GitHubOrganizationCustomRepositoryRoleBuilder();
    }

    public static GitHubOrganizationCustomRepositoryRoleBuilder builder(final GitHubOrganizationCustomRepositoryRole from) {
        return new GitHubOrganizationCustomRepositoryRoleBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .baseRole(from.baseRole())
                .permissions(from.permissions())
                .organization(from.organization())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubOrganizationCustomRepositoryRoleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrganizationCustomRepositoryRoleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrganizationCustomRepositoryRoleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubOrganizationCustomRepositoryRoleBuilder baseRole(final GitHubOrganizationCustomRepositoryRoleBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubOrganizationCustomRepositoryRoleBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubOrganizationCustomRepositoryRoleBuilder organization(final GitHubSimpleUser organization) {
        this.organization = organization;
        return this;
    }

    public GitHubOrganizationCustomRepositoryRoleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrganizationCustomRepositoryRoleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrganizationCustomRepositoryRole build() {
        return new GitHubOrganizationCustomRepositoryRole(id, name, description, baseRole, permissions, organization, createdAt, updatedAt);
    }
}
