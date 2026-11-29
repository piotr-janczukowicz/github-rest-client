package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubOrganizationsPendingInvitationsFilter(
        @Nullable GitHubOrganizationPendingInvitationRole role,
        @Nullable GitHubOrganizationPendingInvitationSource invitationSource) {
    public static GitHubOrganizationsPendingInvitationsFilter empty() {
        return GitHubOrganizationsPendingInvitationsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("role", role, GitHubOrganizationPendingInvitationRole::value)
                .value("invitation_source", invitationSource, GitHubOrganizationPendingInvitationSource::value)
                .build();
    }
}
