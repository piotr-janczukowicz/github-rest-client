package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubListPullRequestArtifactsFilter(@Nullable String commitOid) {
    private static final String PARAM_COMMIT_OID = "commitOid";

    public GitHubListPullRequestArtifactsFilter {
        requireMatches(
                requireMaxLength(requireMinLength(commitOid, 1, PARAM_COMMIT_OID), 64, PARAM_COMMIT_OID),
                GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT,
                PARAM_COMMIT_OID);
    }

    public static GitHubListPullRequestArtifactsFilter empty() {
        return GitHubListPullRequestArtifactsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("commit_oid", commitOid).build();
    }
}
