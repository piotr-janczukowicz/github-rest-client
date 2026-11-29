package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSearchReposFilter(
        String q,
        @Nullable GitHubRepoSearchSort sort,
        @Nullable GitHubSearchOrder order) {
    public GitHubSearchReposFilter {
        requireNotBlank(q, "q");
    }

    public static GitHubSearchReposFilter of(final String q) {
        return GitHubSearchReposFilterBuilder.builder().q(q).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("q", q)
                .value("sort", sort, GitHubRepoSearchSort::value)
                .value("order", order, GitHubSearchOrder::value)
                .build();
    }
}
