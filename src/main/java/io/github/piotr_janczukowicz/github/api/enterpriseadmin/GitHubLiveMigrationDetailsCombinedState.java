package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationDetailsCombinedState(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String status,
        String displayMessage,
        boolean readyForCutover,
        List<String> cutoverBlockers,
        List<GitHubLiveMigrationDetailsCombinedStateRepository> repositories,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLiveMigrationDetailsCombinedStateTerminalFailure terminalFailure) {
    public GitHubLiveMigrationDetailsCombinedState {
        requireNonNull(displayMessage, "displayMessage");
        requireNonNull(cutoverBlockers, "cutoverBlockers");
        requireNonNull(repositories, "repositories");
    }
}
