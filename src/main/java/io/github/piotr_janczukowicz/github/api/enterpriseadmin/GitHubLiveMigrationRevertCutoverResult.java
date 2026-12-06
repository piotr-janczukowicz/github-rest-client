package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
public record GitHubLiveMigrationRevertCutoverResult(
        boolean success,
        boolean unarchivedSourceRepository,
        boolean inProgressCutoverTerminated,
        boolean inProgressMigrationTerminated) {}
