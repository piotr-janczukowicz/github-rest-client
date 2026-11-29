package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProtectedBranchDismissalRestrictions(
        String url,
        String usersUrl,
        String teamsUrl,
        List<GitHubSimpleUser> users,
        List<GitHubTeam> teams,
        @Nullable List<@Nullable GitHubIntegration> apps) {
    public GitHubProtectedBranchDismissalRestrictions {
        requireNonNull(url, "url");
        requireNonNull(usersUrl, "usersUrl");
        requireNonNull(teamsUrl, "teamsUrl");
        requireNonNull(users, "users");
        requireNonNull(teams, "teams");
    }
}
