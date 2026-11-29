package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeScanningAiScanOrgEnablementUpdate(
        @Nullable GitHubCodeScanningAiScanPrScan prScan,
        @Nullable GitHubCodeScanningAiScanPrScan repositoryScan) {
    public GitHubCodeScanningAiScanOrgEnablementUpdate {
        if (prScan == null && repositoryScan == null) {
            throw new IllegalArgumentException("at least one of prScan or repositoryScan is required");
        }
    }
}
