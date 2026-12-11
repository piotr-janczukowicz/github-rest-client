package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubSecretScanningCustomPatternDryRunResult(
        long id,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String customPatternVersion,
        GitHubSecretScanningCustomPatternDryRunResultStatus status,
        int matchCount,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String reason) {
    public GitHubSecretScanningCustomPatternDryRunResult {
        requireNonNull(name, "name");
        requireNonNull(status, "status");
    }
}
