package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateCustomRolePayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubCustomRepositoryRoleCreateBaseRole baseRole;
    private List<String> permissions;

    private GitHubCreateCustomRolePayloadBuilder() {}

    public static GitHubCreateCustomRolePayloadBuilder builder() {
        return new GitHubCreateCustomRolePayloadBuilder();
    }

    public static GitHubCreateCustomRolePayloadBuilder builder(final GitHubCreateCustomRolePayload from) {
        return new GitHubCreateCustomRolePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .baseRole(from.baseRole())
                .permissions(from.permissions());
    }

    public GitHubCreateCustomRolePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCustomRolePayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateCustomRolePayloadBuilder baseRole(final GitHubCustomRepositoryRoleCreateBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubCreateCustomRolePayloadBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubCreateCustomRolePayload build() {
        return new GitHubCreateCustomRolePayload(name, description, baseRole, permissions);
    }
}
