package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationsMembersFilter(
        @Nullable GitHubOrganizationMembersKind filter,
        @Nullable GitHubOrganizationMembersListRole role) {
    public static GitHubOrganizationsMembersFilter empty() {
        return GitHubOrganizationsMembersFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("filter", filter, GitHubOrganizationMembersKind::value)
                .value("role", role, GitHubOrganizationMembersListRole::value)
                .build();
    }
}
