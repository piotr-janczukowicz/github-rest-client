package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyDefaultValue;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubOrganizationCustomPropertyPayload(
        GitHubOrganizationCustomPropertyPayloadValueType valueType,
        @Nullable Boolean required,
        @Nullable OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue,
        @Nullable OptionalNull<String> description,
        @Nullable OptionalNull<List<String>> allowedValues,
        @Nullable OptionalNull<GitHubOrganizationCustomPropertyPayloadValuesEditableBy> valuesEditableBy) {
    public GitHubOrganizationCustomPropertyPayload {
        requireNonNull(valueType, "valueType");
        if (allowedValues != null && allowedValues.value() != null) {
            allowedValues = OptionalNull.of(
                    ListUtils.copyOf(requireSizeAtMost(allowedValues.value(), 200, "allowedValues"), "allowedValues"));
        }
    }
}
