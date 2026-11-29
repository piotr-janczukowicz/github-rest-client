package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateForAuthenticatedUserRepositoryPayload(
        long repositoryId,
        @Nullable String ref,
        @Nullable String location,
        @Nullable GitHubCodespaceGeo geo,
        @Nullable String clientIp,
        @Nullable String machine,
        @Nullable String devcontainerPath,
        @Nullable Boolean multiRepoPermissionsOptOut,
        @Nullable String workingDirectory,
        @Nullable Integer idleTimeoutMinutes,
        @Nullable String displayName,
        @Nullable Integer retentionPeriodMinutes)
        implements GitHubCreateForAuthenticatedUserPayload {
    public GitHubCreateForAuthenticatedUserRepositoryPayload {
        requireBetween(retentionPeriodMinutes, 0, 43_200, "retentionPeriodMinutes");
    }
}
