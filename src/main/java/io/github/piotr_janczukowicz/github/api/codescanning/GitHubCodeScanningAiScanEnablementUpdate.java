package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubCodeScanningAiScanEnablementUpdate(
        @Nullable GitHubCodeScanningAiScanPrScan prScan,
        @Nullable GitHubCodeScanningAiScanPrScan repositoryScan,
        @Nullable GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan scheduledRepositoryScan) {
    public GitHubCodeScanningAiScanEnablementUpdate {
        if (prScan == null && repositoryScan == null && scheduledRepositoryScan == null) {
            throw new IllegalArgumentException(
                    "at least one of prScan, repositoryScan or scheduledRepositoryScan is required");
        }
    }
}
