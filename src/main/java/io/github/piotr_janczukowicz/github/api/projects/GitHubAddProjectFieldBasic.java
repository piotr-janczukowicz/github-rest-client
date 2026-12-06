package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubAddProjectFieldBasic(String name, GitHubAddProjectFieldBasicDataType dataType)
        implements GitHubAddFieldForUserPayload, GitHubAddProjectFieldPayload {
    public GitHubAddProjectFieldBasic {
        requireNonNull(name, "name");
        requireNonNull(dataType, "dataType");
    }
}
