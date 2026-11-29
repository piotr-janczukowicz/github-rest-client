package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCustomPropertyValue(String propertyName, OptionalNull<GitHubCustomPropertyValueValue> value) {
    public GitHubCustomPropertyValue {
        requireNonNull(propertyName, "propertyName");
        requireNonNull(value, "value");
    }
}
