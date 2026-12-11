package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubBulkDryRunRepoCustomPatternsPayload(List<GitHubSecretScanningCustomPatternToDryRun> patterns) {
    public GitHubBulkDryRunRepoCustomPatternsPayload {
        patterns = ListUtils.copyOf(requireSizeBetween(patterns, 1, 100, "patterns"), "patterns");
    }
}
