package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGetRepoRuleSuiteFilter(@Nullable Boolean includeMetadata) {
    public static GitHubGetRepoRuleSuiteFilter empty() {
        return GitHubGetRepoRuleSuiteFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("include_metadata", includeMetadata)
                .build();
    }
}
