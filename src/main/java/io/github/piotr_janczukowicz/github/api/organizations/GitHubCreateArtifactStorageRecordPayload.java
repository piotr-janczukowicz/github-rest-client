package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateArtifactStorageRecordPayload(
        String name,
        String digest,
        @Nullable String version,
        @Nullable String artifactUrl,
        @Nullable String path,
        String registryUrl,
        @Nullable String repository,
        @Nullable GitHubArtifactStorageStatus status,
        @Nullable String githubRepository,
        @Nullable Boolean returnRecords) {
    private static final String PARAM_NAME = "name";
    private static final String PARAM_DIGEST = "digest";
    private static final String PARAM_REGISTRY_URL = "registryUrl";
    private static final String PARAM_GITHUB_REPOSITORY = "githubRepository";

    public GitHubCreateArtifactStorageRecordPayload {
        requireNonNull(name, PARAM_NAME);
        requireMaxLength(requireMinLength(name, 1, PARAM_NAME), 256, PARAM_NAME);
        requireNonNull(digest, PARAM_DIGEST);
        requireMatches(
                requireMaxLength(requireMinLength(digest, 71, PARAM_DIGEST), 71, PARAM_DIGEST),
                GitHubSchemaPatterns.ARTIFACT_DIGEST,
                PARAM_DIGEST);
        requireMaxLength(requireMinLength(version, 1, "version"), 100, "version");
        requireMatches(
                requireMaxLength(artifactUrl, 152, "artifactUrl"), GitHubSchemaPatterns.HTTPS_URL, "artifactUrl");
        requireMaxLength(path, 512, "path");
        requireNonNull(registryUrl, PARAM_REGISTRY_URL);
        requireMatches(
                requireMaxLength(requireMinLength(registryUrl, 1, PARAM_REGISTRY_URL), 256, PARAM_REGISTRY_URL),
                GitHubSchemaPatterns.HTTPS_URL,
                PARAM_REGISTRY_URL);
        requireMaxLength(repository, 128, "repository");
        requireMatches(
                requireMaxLength(
                        requireMinLength(githubRepository, 1, PARAM_GITHUB_REPOSITORY), 100, PARAM_GITHUB_REPOSITORY),
                GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY,
                PARAM_GITHUB_REPOSITORY);
    }
}
