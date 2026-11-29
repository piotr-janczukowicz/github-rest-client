package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeScanningVariantAnalysisRepository(
        long id,
        String name,
        String fullName,
        @JsonProperty("private") boolean isPrivate,
        int stargazersCount,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt) {
    public GitHubCodeScanningVariantAnalysisRepository {
        requireNonNull(name, "name");
        requireNonNull(fullName, "fullName");
    }
}
