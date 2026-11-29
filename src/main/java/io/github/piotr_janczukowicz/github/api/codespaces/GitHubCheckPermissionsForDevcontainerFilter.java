package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCheckPermissionsForDevcontainerFilter(String ref, String devcontainerPath) {
    public GitHubCheckPermissionsForDevcontainerFilter {
        requireNotBlank(ref, "ref");
        requireNotBlank(devcontainerPath, "devcontainerPath");
    }

    public static GitHubCheckPermissionsForDevcontainerFilter of(final String ref, final String devcontainerPath) {
        return GitHubCheckPermissionsForDevcontainerFilterBuilder.builder()
                .ref(ref)
                .devcontainerPath(devcontainerPath)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref", ref)
                .text("devcontainer_path", devcontainerPath)
                .build();
    }
}
