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
public record GitHubLiveMigrationDetails(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLiveMigrationDetailsMigration migration,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLiveMigrationDetailsTargetState targetState,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLiveMigrationDetailsCombinedState combinedState,
        List<GitHubLiveMigrationDetailsMessage> messages) {
    public GitHubLiveMigrationDetails {
        requireNonNull(messages, "messages");
    }
}
