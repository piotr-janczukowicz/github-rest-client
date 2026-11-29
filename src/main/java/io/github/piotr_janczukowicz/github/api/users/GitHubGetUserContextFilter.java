package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGetUserContextFilter(
        @Nullable GitHubUserContextSubjectType subjectType,
        @Nullable String subjectId) {
    public GitHubGetUserContextFilter {
        if ((subjectType == null) != (subjectId == null)) {
            throw new IllegalArgumentException("subjectType and subjectId must both be given or both be null");
        }
    }

    public static GitHubGetUserContextFilter empty() {
        return GitHubGetUserContextFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("subject_type", subjectType, GitHubUserContextSubjectType::value)
                .text("subject_id", subjectId)
                .build();
    }
}
