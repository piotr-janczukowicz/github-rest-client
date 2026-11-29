package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeScanningAutofix(
        GitHubCodeScanningAutofixStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        Instant startedAt) {
    public GitHubCodeScanningAutofix {
        requireNonNull(status, "status");
        requireNonNull(startedAt, "startedAt");
    }
}
