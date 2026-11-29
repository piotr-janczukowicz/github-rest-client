package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProjectField(
        long id,
        @Nullable Long issueFieldId,
        @Nullable String nodeId,
        String projectUrl,
        String name,
        GitHubProjectFieldDataType dataType,
        @Nullable List<GitHubProjectSingleSelectOption> options,
        @Nullable GitHubProjectFieldConfiguration configuration,
        Instant createdAt,
        Instant updatedAt) {
    public GitHubProjectField {
        requireNonNull(projectUrl, "projectUrl");
        requireNonNull(name, "name");
        requireNonNull(dataType, "dataType");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
