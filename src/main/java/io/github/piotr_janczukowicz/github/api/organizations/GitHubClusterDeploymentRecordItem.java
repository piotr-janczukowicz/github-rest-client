package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubClusterDeploymentRecordItem(
        String name,
        String digest,
        @Nullable String version,
        @Nullable GitHubArtifactDeploymentStatus status,
        String deploymentName,
        @Nullable String githubRepository,
        @Nullable Map<String, String> tags,
        @Nullable List<GitHubArtifactRuntimeRisk> runtimeRisks) {
    private static final String PARAM_NAME = "name";
    private static final String PARAM_DIGEST = "digest";
    private static final String PARAM_DEPLOYMENT_NAME = "deploymentName";

    public GitHubClusterDeploymentRecordItem {
        requireNonNull(name, PARAM_NAME);
        requireMaxLength(requireMinLength(name, 1, PARAM_NAME), 256, PARAM_NAME);
        requireNonNull(digest, PARAM_DIGEST);
        requireMatches(
                requireMaxLength(requireMinLength(digest, 71, PARAM_DIGEST), 71, PARAM_DIGEST),
                GitHubSchemaPatterns.ARTIFACT_DIGEST,
                PARAM_DIGEST);
        requireMaxLength(version, 100, "version");
        requireNonNull(deploymentName, PARAM_DEPLOYMENT_NAME);
        requireMaxLength(requireMinLength(deploymentName, 1, PARAM_DEPLOYMENT_NAME), 256, PARAM_DEPLOYMENT_NAME);
        requireMatches(
                requireMaxLength(githubRepository, 100, "githubRepository"),
                GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY,
                "githubRepository");
        tags = MapUtils.copy(tags);
        runtimeRisks =
                ListUtils.copy(requireUniqueItems(requireSizeAtMost(runtimeRisks, 4, "runtimeRisks"), "runtimeRisks"));
    }
}
