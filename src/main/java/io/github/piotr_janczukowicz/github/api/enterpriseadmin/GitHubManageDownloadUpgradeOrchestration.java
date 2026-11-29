package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@GhesVersions(since = "3.22")
@RecordBuilder
public record GitHubManageDownloadUpgradeOrchestration(
        String message, String downloadId, int maxParallel, int totalNodes) {
    public GitHubManageDownloadUpgradeOrchestration {
        requireNonNull(message, "message");
        requireNonNull(downloadId, "downloadId");
    }
}
