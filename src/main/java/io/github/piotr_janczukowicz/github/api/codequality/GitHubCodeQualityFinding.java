package io.github.piotr_janczukowicz.github.api.codequality;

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
public record GitHubCodeQualityFinding(
        int number,
        GitHubCodeQualityFindingState state,
        String url,
        GitHubCodeQualityFindingRule rule,
        GitHubCodeQualityFindingLocation location,
        GitHubCodeQualityFindingMessage message,
        @Nullable Instant createdAt) {
    public GitHubCodeQualityFinding {
        requireNonNull(state, "state");
        requireNonNull(url, "url");
        requireNonNull(rule, "rule");
        requireNonNull(location, "location");
        requireNonNull(message, "message");
    }
}
