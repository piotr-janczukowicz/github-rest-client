package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPatchCustomOrganizationRolePayloadBuilder {

    private String name;
    private String description;
    private List<String> permissions;
    private GitHubCustomOrganizationRoleUpdateBaseRole baseRole;

    private GitHubPatchCustomOrganizationRolePayloadBuilder() {}

    public static GitHubPatchCustomOrganizationRolePayloadBuilder builder() {
        return new GitHubPatchCustomOrganizationRolePayloadBuilder();
    }

    public static GitHubPatchCustomOrganizationRolePayloadBuilder builder(final GitHubPatchCustomOrganizationRolePayload from) {
        return new GitHubPatchCustomOrganizationRolePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .permissions(from.permissions())
                .baseRole(from.baseRole());
    }

    public GitHubPatchCustomOrganizationRolePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPatchCustomOrganizationRolePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubPatchCustomOrganizationRolePayloadBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubPatchCustomOrganizationRolePayloadBuilder baseRole(final GitHubCustomOrganizationRoleUpdateBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubPatchCustomOrganizationRolePayload build() {
        return new GitHubPatchCustomOrganizationRolePayload(name, description, permissions, baseRole);
    }
}
