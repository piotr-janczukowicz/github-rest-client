package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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
public record GitHubApiInsightsTimeStatsFilter(
        Instant minTimestamp, @Nullable Instant maxTimestamp, String timestampIncrement) {

    public GitHubApiInsightsTimeStatsFilter {
        requireNonNull(minTimestamp, "minTimestamp");
        requireNotBlank(timestampIncrement, "timestampIncrement");
    }

    public static GitHubApiInsightsTimeStatsFilter of(final Instant minTimestamp, final String timestampIncrement) {
        return GitHubApiInsightsTimeStatsFilterBuilder.builder()
                .minTimestamp(minTimestamp)
                .timestampIncrement(timestampIncrement)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("min_timestamp", minTimestamp)
                .value("max_timestamp", maxTimestamp)
                .text("timestamp_increment", timestampIncrement)
                .build();
    }
}
