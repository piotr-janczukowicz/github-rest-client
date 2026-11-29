package io.github.piotr_janczukowicz.github.api.checks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListSuitesForRefFilter(
        @Nullable Long appId, @Nullable String checkName) {
    public static GitHubListSuitesForRefFilter empty() {
        return GitHubListSuitesForRefFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("app_id", appId)
                .text("check_name", checkName)
                .build();
    }
}
