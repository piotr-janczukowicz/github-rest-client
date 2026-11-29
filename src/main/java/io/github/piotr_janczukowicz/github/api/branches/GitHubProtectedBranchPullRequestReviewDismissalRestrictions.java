package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProtectedBranchPullRequestReviewDismissalRestrictions(
        @Nullable List<GitHubSimpleUser> users,
        @Nullable List<GitHubTeam> teams,
        @Nullable List<@Nullable GitHubIntegration> apps,
        @Nullable String url,
        @Nullable String usersUrl,
        @Nullable String teamsUrl) {}
