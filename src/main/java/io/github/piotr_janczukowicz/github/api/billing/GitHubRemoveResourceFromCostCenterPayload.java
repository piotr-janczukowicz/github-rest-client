package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubRemoveResourceFromCostCenterPayload(
        @Nullable List<String> users,
        @Nullable List<String> organizations,
        @Nullable List<String> repositories,
        @Nullable List<String> enterpriseTeams) {
    public GitHubRemoveResourceFromCostCenterPayload {
        users = ListUtils.copy(users);
        organizations = ListUtils.copy(organizations);
        repositories = ListUtils.copy(repositories);
        enterpriseTeams = ListUtils.copy(enterpriseTeams);
        if (users == null && organizations == null && repositories == null && enterpriseTeams == null) {
            throw new IllegalArgumentException(
                    "at least one of users, organizations, repositories or enterpriseTeams is required");
        }
    }
}
