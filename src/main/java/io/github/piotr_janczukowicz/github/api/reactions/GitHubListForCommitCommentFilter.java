package io.github.piotr_janczukowicz.github.api.reactions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListForCommitCommentFilter(@Nullable GitHubReactionContent content) {
    public static GitHubListForCommitCommentFilter empty() {
        return GitHubListForCommitCommentFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("content", content, GitHubReactionContent::value)
                .build();
    }
}
