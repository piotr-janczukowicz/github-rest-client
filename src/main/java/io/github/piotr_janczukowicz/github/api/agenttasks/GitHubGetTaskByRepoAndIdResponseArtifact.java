package io.github.piotr_janczukowicz.github.api.agenttasks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetTaskByRepoAndIdResponseArtifact(
        GitHubGetTaskByRepoAndIdResponseArtifactProvider provider,
        GitHubGetTaskByRepoAndIdResponseArtifactType type,
        GitHubGetTaskByRepoAndIdResponseArtifactData data) {
    public GitHubGetTaskByRepoAndIdResponseArtifact {
        requireNonNull(provider, "provider");
        requireNonNull(type, "type");
        requireNonNull(data, "data");
    }
}
