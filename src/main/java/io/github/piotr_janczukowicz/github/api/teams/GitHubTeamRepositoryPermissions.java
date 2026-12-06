package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubTeamRepositoryPermissions(
        boolean admin,
        boolean pull,
        @Nullable Boolean triage,
        boolean push,
        @Nullable Boolean maintain) {}
