package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSearchCodeFilter(
        String q,
        @Deprecated @Nullable GitHubCodeSearchSort sort,
        @Deprecated @Nullable GitHubSearchOrder order) {
    public GitHubSearchCodeFilter {
        requireNotBlank(q, "q");
    }

    public static GitHubSearchCodeFilter of(final String q) {
        return GitHubSearchCodeFilterBuilder.builder().q(q).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("q", q)
                .value("sort", sort, GitHubCodeSearchSort::value)
                .value("order", order, GitHubSearchOrder::value)
                .build();
    }
}
