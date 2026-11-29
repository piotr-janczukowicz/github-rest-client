package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGetRepoRulesetsFilter(
        @Nullable Boolean includesParents, @Nullable String targets) {
    public static GitHubGetRepoRulesetsFilter empty() {
        return GitHubGetRepoRulesetsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("includes_parents", includesParents)
                .text("targets", targets)
                .build();
    }
}
