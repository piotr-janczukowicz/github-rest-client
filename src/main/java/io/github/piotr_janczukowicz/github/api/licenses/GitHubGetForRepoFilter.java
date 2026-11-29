package io.github.piotr_janczukowicz.github.api.licenses;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGetForRepoFilter(@Nullable String ref) {
    public static GitHubGetForRepoFilter empty() {
        return GitHubGetForRepoFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("ref", ref).build();
    }
}
