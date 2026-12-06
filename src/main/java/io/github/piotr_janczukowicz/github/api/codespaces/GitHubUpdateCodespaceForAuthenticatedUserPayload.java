package io.github.piotr_janczukowicz.github.api.codespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubUpdateCodespaceForAuthenticatedUserPayload(
        @Nullable String machine,
        @Nullable String displayName,
        @Nullable List<String> recentFolders) {
    public GitHubUpdateCodespaceForAuthenticatedUserPayload {
        recentFolders = ListUtils.copy(recentFolders);
    }
}
