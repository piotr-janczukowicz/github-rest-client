package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTeamMembership(String url, GitHubTeamRole role, GitHubTeamMembershipState state) {
    public GitHubTeamMembership {
        requireNonNull(url, "url");
        requireNonNull(role, "role");
        requireNonNull(state, "state");
    }
}
