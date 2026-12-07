package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubSecretScanningLocationActionsLog(
        String path,

        int startLine,
        int endLine,
        int startColumn,
        int endColumn,
        @Nullable String commitSha,
        @Nullable Long workflowRunId,
        @Nullable Long jobId,
        @Nullable String htmlUrl)
        implements GitHubSecretScanningFirstDetectedLocation, GitHubSecretScanningLocationDetails {
    public GitHubSecretScanningLocationActionsLog {
        requireNonNull(path, "path");
    }
}
