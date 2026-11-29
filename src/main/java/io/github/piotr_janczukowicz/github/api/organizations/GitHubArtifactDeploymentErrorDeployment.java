package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubArtifactDeploymentErrorDeployment(
        @Nullable String name,
        @Nullable String digest,
        @Nullable String deploymentName,
        @Nullable String version,
        @Nullable String status,
        @Nullable String githubRepository,
        @Nullable Map<String, String> tags,
        @Nullable List<String> runtimeRisks) {}
