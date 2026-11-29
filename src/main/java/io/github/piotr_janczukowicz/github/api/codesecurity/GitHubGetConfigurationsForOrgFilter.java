package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGetConfigurationsForOrgFilter(@Nullable GitHubGetConfigurationsForOrgTargetType targetType) {
    public static GitHubGetConfigurationsForOrgFilter empty() {
        return GitHubGetConfigurationsForOrgFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("target_type", targetType, GitHubGetConfigurationsForOrgTargetType::value)
                .build();
    }
}
