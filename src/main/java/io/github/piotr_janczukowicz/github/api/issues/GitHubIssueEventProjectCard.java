package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueEventProjectCard(
        String url,
        long id,
        String projectUrl,
        long projectId,
        String columnName,
        @Nullable String previousColumnName) {
    public GitHubIssueEventProjectCard {
        requireNonNull(url, "url");
        requireNonNull(projectUrl, "projectUrl");
        requireNonNull(columnName, "columnName");
    }
}
