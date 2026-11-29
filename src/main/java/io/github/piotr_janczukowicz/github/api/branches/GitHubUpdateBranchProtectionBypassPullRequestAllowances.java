package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateBranchProtectionBypassPullRequestAllowances(
        @Nullable List<String> users,
        @Nullable List<String> teams,
        @Nullable List<String> apps) {
    public GitHubUpdateBranchProtectionBypassPullRequestAllowances {
        users = ListUtils.copy(users);
        teams = ListUtils.copy(teams);
        apps = ListUtils.copy(apps);
    }
}
