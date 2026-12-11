package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubBulkDryRunOrgCustomPatternsPayload(
        List<GitHubSecretScanningCustomPatternToDryRun> patterns,
        @Nullable List<Long> selectedRepositoryIds) {
    public GitHubBulkDryRunOrgCustomPatternsPayload {
        patterns = ListUtils.copyOf(requireSizeBetween(patterns, 1, 100, "patterns"), "patterns");
        selectedRepositoryIds =
                ListUtils.copy(requireSizeBetween(selectedRepositoryIds, 1, 10, "selectedRepositoryIds"));
    }
}
