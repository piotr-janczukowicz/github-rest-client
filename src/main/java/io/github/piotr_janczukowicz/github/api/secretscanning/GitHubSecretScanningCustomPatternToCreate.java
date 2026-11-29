package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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
public record GitHubSecretScanningCustomPatternToCreate(
        String name,
        String pattern,
        @Nullable String startDelimiter,
        @Nullable String endDelimiter,
        @Nullable List<String> mustMatch,
        @Nullable List<String> mustNotMatch) {
    public GitHubSecretScanningCustomPatternToCreate {
        requireNonNull(name, "name");
        requireNonNull(pattern, "pattern");
        mustMatch = ListUtils.copy(mustMatch);
        mustNotMatch = ListUtils.copy(mustNotMatch);
    }
}
