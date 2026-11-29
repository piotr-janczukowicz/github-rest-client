package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubArtifactDeploymentRecord(
        @Nullable Long id,
        @Nullable String digest,
        @Nullable String logicalEnvironment,
        @Nullable String physicalEnvironment,
        @Nullable String cluster,
        @Nullable String deploymentName,
        @Nullable Map<String, String> tags,
        @Nullable List<GitHubArtifactRuntimeRisk> runtimeRisks,

        @Nullable Instant createdAt,

        @Nullable Instant updatedAt,

        @Nullable Long attestationId) {
    public GitHubArtifactDeploymentRecord {
        requireSizeAtMost(runtimeRisks, 4, "runtimeRisks");
    }
}
