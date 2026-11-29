package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSearchLabelsFilter(
        long repositoryId,
        String q,
        @Nullable GitHubLabelSearchSort sort,
        @Nullable GitHubSearchOrder order) {
    public GitHubSearchLabelsFilter {
        requireNotBlank(q, "q");
    }

    public static GitHubSearchLabelsFilter of(final long repositoryId, final String q) {
        return GitHubSearchLabelsFilterBuilder.builder()
                .repositoryId(repositoryId)
                .q(q)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("repository_id", repositoryId)
                .text("q", q)
                .value("sort", sort, GitHubLabelSearchSort::value)
                .value("order", order, GitHubSearchOrder::value)
                .build();
    }
}
