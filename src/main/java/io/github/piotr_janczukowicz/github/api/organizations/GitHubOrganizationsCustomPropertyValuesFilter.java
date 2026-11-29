package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationsCustomPropertyValuesFilter(
        @Nullable String repositoryQuery) {
    public static GitHubOrganizationsCustomPropertyValuesFilter empty() {
        return GitHubOrganizationsCustomPropertyValuesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("repository_query", repositoryQuery)
                .build();
    }
}
