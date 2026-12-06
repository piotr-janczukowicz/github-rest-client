package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateCustomOrganizationRolePayloadBuilder {

    private String name;
    private String description;
    private List<String> permissions;
    private GitHubCustomOrganizationRoleCreateBaseRole baseRole;

    private GitHubCreateCustomOrganizationRolePayloadBuilder() {}

    public static GitHubCreateCustomOrganizationRolePayloadBuilder builder() {
        return new GitHubCreateCustomOrganizationRolePayloadBuilder();
    }

    public static GitHubCreateCustomOrganizationRolePayloadBuilder builder(final GitHubCreateCustomOrganizationRolePayload from) {
        return new GitHubCreateCustomOrganizationRolePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .permissions(from.permissions())
                .baseRole(from.baseRole());
    }

    public GitHubCreateCustomOrganizationRolePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCustomOrganizationRolePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateCustomOrganizationRolePayloadBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubCreateCustomOrganizationRolePayloadBuilder baseRole(final GitHubCustomOrganizationRoleCreateBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubCreateCustomOrganizationRolePayload build() {
        return new GitHubCreateCustomOrganizationRolePayload(name, description, permissions, baseRole);
    }
}
