package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTeamAccessRestrictionsPayload(List<String> teams) {
    public GitHubTeamAccessRestrictionsPayload {
        teams = ListUtils.copyOf(teams, "teams");
    }
}
