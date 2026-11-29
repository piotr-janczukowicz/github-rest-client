package io.github.piotr_janczukowicz.github.api.activity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListRepoNotificationsForAuthenticatedUserFilter(
        @Nullable Boolean all,
        @Nullable Boolean isDone,
        @Nullable Boolean participating,
        @Nullable Instant since,
        @Nullable Instant before) {
    public static GitHubListRepoNotificationsForAuthenticatedUserFilter empty() {
        return GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("all", all)
                .value("is_done", isDone)
                .value("participating", participating)
                .value("since", since)
                .value("before", before)
                .build();
    }
}
