package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder {

    private GitHubUpsertTeamRepositoryPermissionLegacyPermission permission;

    private GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder() {}

    public static GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder builder() {
        return new GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder();
    }

    public static GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder builder(final GitHubUpsertTeamRepositoryPermissionLegacyPayload from) {
        return new GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder()
                .permission(from.permission());
    }

    public GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder permission(final GitHubUpsertTeamRepositoryPermissionLegacyPermission permission) {
        this.permission = permission;
        return this;
    }

    public GitHubUpsertTeamRepositoryPermissionLegacyPayload build() {
        return new GitHubUpsertTeamRepositoryPermissionLegacyPayload(permission);
    }
}
