package io.github.piotr_janczukowicz.github.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListDeploymentsFilter(
        @Nullable String sha,
        @Nullable String ref,
        @Nullable String task,
        @Nullable String environment) {
    public static GitHubListDeploymentsFilter empty() {
        return GitHubListDeploymentsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("sha", sha)
                .text("ref", ref)
                .text("task", task)
                .text("environment", environment)
                .build();
    }
}
