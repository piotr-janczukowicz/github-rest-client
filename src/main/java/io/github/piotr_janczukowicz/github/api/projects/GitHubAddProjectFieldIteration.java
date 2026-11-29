package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubAddProjectFieldIteration(
        String name,
        GitHubAddProjectFieldIterationDataType dataType,
        GitHubProjectFieldIterationConfiguration iterationConfiguration)
        implements GitHubAddFieldForUserPayload, GitHubAddProjectFieldPayload {
    public GitHubAddProjectFieldIteration {
        requireNonNull(name, "name");
        requireNonNull(dataType, "dataType");
        requireNonNull(iterationConfiguration, "iterationConfiguration");
    }
}
