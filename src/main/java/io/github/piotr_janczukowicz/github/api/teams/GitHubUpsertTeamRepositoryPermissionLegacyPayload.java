package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitHubUpsertTeamRepositoryPermissionLegacyPayload(
        @Nullable GitHubUpsertTeamRepositoryPermissionLegacyPermission permission) {}
