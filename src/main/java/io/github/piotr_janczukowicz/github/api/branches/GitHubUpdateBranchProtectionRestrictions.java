package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateBranchProtectionRestrictions(
        List<String> users, List<String> teams, @Nullable List<String> apps) {
    public GitHubUpdateBranchProtectionRestrictions {
        users = ListUtils.copyOf(users, "users");
        teams = ListUtils.copyOf(teams, "teams");
        apps = ListUtils.copy(apps);
    }
}
