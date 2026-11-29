package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateProjectItemFieldPayload(long id, OptionalNull<GitHubUpdateProjectItemFieldValue> value) {
    public GitHubUpdateProjectItemFieldPayload {
        requireNonNull(value, "value");
    }
}
