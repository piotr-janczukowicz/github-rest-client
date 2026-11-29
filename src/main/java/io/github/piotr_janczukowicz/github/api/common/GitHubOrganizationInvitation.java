package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubOrganizationInvitation(
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String login,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String email,
        String role,

        Instant createdAt,

        @Nullable Instant failedAt,

        @Nullable String failedReason,
        GitHubSimpleUser inviter,
        int teamCount,
        String nodeId,
        String invitationTeamsUrl,
        @Nullable String invitationSource) {
    public GitHubOrganizationInvitation {
        requireNonNull(role, "role");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(inviter, "inviter");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(invitationTeamsUrl, "invitationTeamsUrl");
    }
}
