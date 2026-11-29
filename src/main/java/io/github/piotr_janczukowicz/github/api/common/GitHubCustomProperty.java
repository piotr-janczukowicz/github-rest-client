package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCustomProperty(
        String propertyName,
        @Nullable String url,
        @Nullable GitHubCustomPropertySourceType sourceType,
        GitHubCustomPropertyValueType valueType,
        @Nullable Boolean required,
        @Nullable GitHubCustomPropertyDefaultValue defaultValue,
        @Nullable String description,
        @Nullable List<String> allowedValues,
        @Nullable GitHubCustomPropertyValuesEditableBy valuesEditableBy,
        @Nullable String regex,
        @Nullable Boolean requireExplicitValues) {
    public GitHubCustomProperty {
        requireNonNull(propertyName, "propertyName");
        requireNonNull(valueType, "valueType");
    }
}
