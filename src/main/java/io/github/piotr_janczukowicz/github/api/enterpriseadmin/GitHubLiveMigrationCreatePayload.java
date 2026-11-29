package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationCreatePayload(
        String sourceOrganizationLogin,
        String sourceRepositoryName,
        String targetOrganizationLogin,
        String targetRepositoryName,
        String targetApiEndpoint,
        String patName,
        @Nullable GitHubLiveMigrationCreatePayloadTargetVisibility targetVisibility) {
    public GitHubLiveMigrationCreatePayload {
        requireNonNull(sourceOrganizationLogin, "sourceOrganizationLogin");
        requireNonNull(sourceRepositoryName, "sourceRepositoryName");
        requireNonNull(targetOrganizationLogin, "targetOrganizationLogin");
        requireNonNull(targetRepositoryName, "targetRepositoryName");
        requireNonNull(targetApiEndpoint, "targetApiEndpoint");
        requireNonNull(patName, "patName");
    }
}
