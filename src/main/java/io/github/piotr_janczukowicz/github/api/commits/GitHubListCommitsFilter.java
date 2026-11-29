package io.github.piotr_janczukowicz.github.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListCommitsFilter(
        @Nullable String sha,
        @Nullable String path,
        @Nullable String author,
        @Nullable String committer,
        @Nullable Instant since,
        @Nullable Instant until) {
    public static GitHubListCommitsFilter empty() {
        return GitHubListCommitsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("sha", sha)
                .text("path", path)
                .text("author", author)
                .text("committer", committer)
                .value("since", since)
                .value("until", until)
                .build();
    }
}
