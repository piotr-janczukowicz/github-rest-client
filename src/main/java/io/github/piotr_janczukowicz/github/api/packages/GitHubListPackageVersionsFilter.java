package io.github.piotr_janczukowicz.github.api.packages;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListPackageVersionsFilter(@Nullable GitHubPackageVersionState state) {
    public static GitHubListPackageVersionsFilter empty() {
        return GitHubListPackageVersionsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("state", state, GitHubPackageVersionState::value)
                .build();
    }
}
