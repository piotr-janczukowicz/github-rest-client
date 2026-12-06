package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateCustomRepoRolePayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubCustomRepositoryRoleCreateBaseRole baseRole;
    private List<String> permissions;

    private GitHubCreateCustomRepoRolePayloadBuilder() {}

    public static GitHubCreateCustomRepoRolePayloadBuilder builder() {
        return new GitHubCreateCustomRepoRolePayloadBuilder();
    }

    public static GitHubCreateCustomRepoRolePayloadBuilder builder(final GitHubCreateCustomRepoRolePayload from) {
        return new GitHubCreateCustomRepoRolePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .baseRole(from.baseRole())
                .permissions(from.permissions());
    }

    public GitHubCreateCustomRepoRolePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCustomRepoRolePayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateCustomRepoRolePayloadBuilder baseRole(final GitHubCustomRepositoryRoleCreateBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubCreateCustomRepoRolePayloadBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubCreateCustomRepoRolePayload build() {
        return new GitHubCreateCustomRepoRolePayload(name, description, baseRole, permissions);
    }
}
