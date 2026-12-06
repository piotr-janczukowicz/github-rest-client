package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubListTeamMembersFilter(@Nullable GitHubTeamMembersListRole role) {
    public static GitHubListTeamMembersFilter empty() {
        return GitHubListTeamMembersFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("role", role, GitHubTeamMembersListRole::value)
                .build();
    }
}
