package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
@RecordBuilder
public record GitHubBulkDeleteSecretScanningCustomPatternsPayload(
        List<GitHubSecretScanningCustomPatternToDelete> patterns,
        @Nullable GitHubSecretScanningCustomPatternPostDeleteAction postDeleteAction) {
    public GitHubBulkDeleteSecretScanningCustomPatternsPayload {
        patterns = ListUtils.copyOf(requireSizeAtMost(patterns, 500, "patterns"), "patterns");
    }
}
