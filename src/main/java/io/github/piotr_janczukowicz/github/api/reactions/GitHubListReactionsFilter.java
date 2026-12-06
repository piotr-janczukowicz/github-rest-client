package io.github.piotr_janczukowicz.github.api.reactions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubListReactionsFilter(@Nullable GitHubReactionContent content) {
    public static GitHubListReactionsFilter empty() {
        return GitHubListReactionsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("content", content, GitHubReactionContent::value)
                .build();
    }
}
