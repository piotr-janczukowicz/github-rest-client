package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubAddProjectFieldSingleSelect(
        String name,
        GitHubAddProjectFieldSingleSelectDataType dataType,
        List<GitHubProjectFieldSingleSelectOption> singleSelectOptions)
        implements GitHubAddFieldForUserPayload, GitHubAddProjectFieldPayload {
    public GitHubAddProjectFieldSingleSelect {
        requireNonNull(name, "name");
        requireNonNull(dataType, "dataType");
        singleSelectOptions = ListUtils.copyOf(singleSelectOptions, "singleSelectOptions");
    }
}
