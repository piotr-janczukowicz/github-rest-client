package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubCodeScanningAiScanEnablement(
        GitHubCodeScanningAiScanPrScan prScan,
        @Nullable GitHubCodeScanningAiScanPrScan repositoryScan,
        @Nullable GitHubCodeScanningAiScanEnablementScheduledRepositoryScan scheduledRepositoryScan) {
    public GitHubCodeScanningAiScanEnablement {
        requireNonNull(prScan, "prScan");
    }
}
