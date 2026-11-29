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
public record GitHubCreateArtifactDeploymentRecordPayload(
        String name,
        String digest,
        @Nullable String version,
        GitHubArtifactDeploymentStatus status,
        String logicalEnvironment,
        @Nullable String physicalEnvironment,
        @Nullable String cluster,
        String deploymentName,
        @Nullable Map<String, String> tags,
        @Nullable List<GitHubArtifactRuntimeRisk> runtimeRisks,
        @Nullable String githubRepository,
        @Nullable Boolean returnRecords) {
    private static final String PARAM_NAME = "name";
    private static final String PARAM_DIGEST = "digest";
    private static final String PARAM_LOGICAL_ENVIRONMENT = "logicalEnvironment";
    private static final String PARAM_GITHUB_REPOSITORY = "githubRepository";

    public GitHubCreateArtifactDeploymentRecordPayload {
        requireNonNull(name, PARAM_NAME);
        requireMaxLength(requireMinLength(name, 1, PARAM_NAME), 256, PARAM_NAME);
        requireNonNull(digest, PARAM_DIGEST);
        requireMatches(
                requireMaxLength(requireMinLength(digest, 71, PARAM_DIGEST), 71, PARAM_DIGEST),
                GitHubSchemaPatterns.ARTIFACT_DIGEST,
                PARAM_DIGEST);
        requireMaxLength(requireMinLength(version, 1, "version"), 100, "version");
        requireNonNull(status, "status");
        requireNonNull(logicalEnvironment, PARAM_LOGICAL_ENVIRONMENT);
        requireMaxLength(
                requireMinLength(logicalEnvironment, 1, PARAM_LOGICAL_ENVIRONMENT), 128, PARAM_LOGICAL_ENVIRONMENT);
        requireMaxLength(physicalEnvironment, 128, "physicalEnvironment");
        requireMaxLength(cluster, 128, "cluster");
        requireNonNull(deploymentName, "deploymentName");
        requireMaxLength(deploymentName, 256, "deploymentName");
        tags = MapUtils.copy(requireSizeAtMost(tags, 5, "tags"));
        runtimeRisks =
                ListUtils.copy(requireUniqueItems(requireSizeAtMost(runtimeRisks, 4, "runtimeRisks"), "runtimeRisks"));
        requireMatches(
                requireMaxLength(
                        requireMinLength(githubRepository, 1, PARAM_GITHUB_REPOSITORY), 100, PARAM_GITHUB_REPOSITORY),
                GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY,
                PARAM_GITHUB_REPOSITORY);
    }
}
