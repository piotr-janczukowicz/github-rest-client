package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListProjectItemsFilter(
        @Nullable String q, @Nullable List<String> fields) {
    public GitHubListProjectItemsFilter {
        fields = ListUtils.copy(requireSizeAtMost(fields, 50, "fields"));
    }

    public static GitHubListProjectItemsFilter empty() {
        return GitHubListProjectItemsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("q", q).list("fields", fields).build();
    }
}
