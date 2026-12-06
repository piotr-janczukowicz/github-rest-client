package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateCustomRolePayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubCustomRepositoryRoleUpdateBaseRole baseRole;
    private List<String> permissions;

    private GitHubUpdateCustomRolePayloadBuilder() {}

    public static GitHubUpdateCustomRolePayloadBuilder builder() {
        return new GitHubUpdateCustomRolePayloadBuilder();
    }

    public static GitHubUpdateCustomRolePayloadBuilder builder(final GitHubUpdateCustomRolePayload from) {
        return new GitHubUpdateCustomRolePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .baseRole(from.baseRole())
                .permissions(from.permissions());
    }

    public GitHubUpdateCustomRolePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCustomRolePayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateCustomRolePayloadBuilder baseRole(final GitHubCustomRepositoryRoleUpdateBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubUpdateCustomRolePayloadBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubUpdateCustomRolePayload build() {
        return new GitHubUpdateCustomRolePayload(name, description, baseRole, permissions);
    }
}
