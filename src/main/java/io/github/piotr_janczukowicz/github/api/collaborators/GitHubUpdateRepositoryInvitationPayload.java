package io.github.piotr_janczukowicz.github.api.collaborators;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateRepositoryInvitationPayload(
        @Nullable GitHubRepositoryInvitationPermission permissions) {}
