package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubApiInsightsSubjectStatsFilter(
        Instant minTimestamp,

        @Nullable Instant maxTimestamp,

        @Nullable GitHubDirection direction,
        @Nullable List<GitHubApiInsightsSort> sort,
        @Nullable String subjectNameSubstring) {
    public GitHubApiInsightsSubjectStatsFilter {
        requireNonNull(minTimestamp, "minTimestamp");
        sort = ListUtils.copy(sort);
    }

    public static GitHubApiInsightsSubjectStatsFilter of(final Instant minTimestamp) {
        return GitHubApiInsightsSubjectStatsFilterBuilder.builder()
                .minTimestamp(minTimestamp)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("min_timestamp", minTimestamp)
                .value("max_timestamp", maxTimestamp)
                .value("direction", direction, GitHubDirection::value)
                .list("sort", sort, GitHubApiInsightsSort::value)
                .text("subject_name_substring", subjectNameSubstring)
                .build();
    }
}
