package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCreateInstallationPayload(
        String clientId,
        GitHubCreateInstallationRepositorySelection repositorySelection,
        @Nullable List<String> repositories) {
    public GitHubCreateInstallationPayload {
        requireNonNull(clientId, "clientId");
        requireNonNull(repositorySelection, "repositorySelection");
        repositories = ListUtils.copy(requireSizeAtMost(repositories, 50, "repositories"));
        if (repositorySelection == GitHubCreateInstallationRepositorySelection.SELECTED && repositories == null) {
            throw new IllegalArgumentException("repositories is required when repositorySelection is selected");
        }
    }
}
