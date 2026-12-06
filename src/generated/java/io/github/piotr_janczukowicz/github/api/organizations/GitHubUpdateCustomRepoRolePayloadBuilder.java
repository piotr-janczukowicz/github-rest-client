package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateCustomRepoRolePayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubCustomRepositoryRoleUpdateBaseRole baseRole;
    private List<String> permissions;

    private GitHubUpdateCustomRepoRolePayloadBuilder() {}

    public static GitHubUpdateCustomRepoRolePayloadBuilder builder() {
        return new GitHubUpdateCustomRepoRolePayloadBuilder();
    }

    public static GitHubUpdateCustomRepoRolePayloadBuilder builder(final GitHubUpdateCustomRepoRolePayload from) {
        return new GitHubUpdateCustomRepoRolePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .baseRole(from.baseRole())
                .permissions(from.permissions());
    }

    public GitHubUpdateCustomRepoRolePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCustomRepoRolePayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateCustomRepoRolePayloadBuilder baseRole(final GitHubCustomRepositoryRoleUpdateBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubUpdateCustomRepoRolePayloadBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubUpdateCustomRepoRolePayload build() {
        return new GitHubUpdateCustomRepoRolePayload(name, description, baseRole, permissions);
    }
}
