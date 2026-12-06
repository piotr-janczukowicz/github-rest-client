package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpsertTeamRepositoryPermissionPayloadBuilder {

    private String permission;

    private GitHubUpsertTeamRepositoryPermissionPayloadBuilder() {}

    public static GitHubUpsertTeamRepositoryPermissionPayloadBuilder builder() {
        return new GitHubUpsertTeamRepositoryPermissionPayloadBuilder();
    }

    public static GitHubUpsertTeamRepositoryPermissionPayloadBuilder builder(final GitHubUpsertTeamRepositoryPermissionPayload from) {
        return new GitHubUpsertTeamRepositoryPermissionPayloadBuilder()
                .permission(from.permission());
    }

    public GitHubUpsertTeamRepositoryPermissionPayloadBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubUpsertTeamRepositoryPermissionPayload build() {
        return new GitHubUpsertTeamRepositoryPermissionPayload(permission);
    }
}
