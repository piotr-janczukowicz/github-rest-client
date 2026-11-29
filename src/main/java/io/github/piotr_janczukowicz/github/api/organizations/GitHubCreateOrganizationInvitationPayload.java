package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateOrganizationInvitationPayload(
        @Nullable Long inviteeId,
        @Nullable String email,
        @Nullable GitHubOrganizationInvitationRole role,
        @Nullable List<Long> teamIds) {
    public GitHubCreateOrganizationInvitationPayload {
        teamIds = ListUtils.copy(teamIds);
        if (inviteeId == null && email == null) {
            throw new IllegalArgumentException("at least one of inviteeId or email is required");
        }
    }
}
