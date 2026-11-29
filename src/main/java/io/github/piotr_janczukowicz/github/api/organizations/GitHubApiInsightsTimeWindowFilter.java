package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubApiInsightsTimeWindowFilter(
        Instant minTimestamp, @Nullable Instant maxTimestamp) {

    public GitHubApiInsightsTimeWindowFilter {
        requireNonNull(minTimestamp, "minTimestamp");
    }

    public static GitHubApiInsightsTimeWindowFilter of(final Instant minTimestamp) {
        return GitHubApiInsightsTimeWindowFilterBuilder.builder()
                .minTimestamp(minTimestamp)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("min_timestamp", minTimestamp)
                .value("max_timestamp", maxTimestamp)
                .build();
    }
}
