package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubCreateOrUpdatePullRequestArtifactPayload(
        @Nullable GitHubCreateOrUpdatePullRequestArtifactType type,
        String body,
        @Nullable String commitOid) {
    private static final String PARAM_COMMIT_OID = "commitOid";

    public GitHubCreateOrUpdatePullRequestArtifactPayload {
        requireNonNull(body, "body");
        requireMinLength(body, 1, "body");
        requireMatches(
                requireMaxLength(requireMinLength(commitOid, 40, PARAM_COMMIT_OID), 64, PARAM_COMMIT_OID),
                GitHubSchemaPatterns.COMMIT_OID,
                PARAM_COMMIT_OID);
    }
}
