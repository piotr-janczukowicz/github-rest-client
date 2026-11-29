package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCustomPropertyBase(
        @Nullable String propertyName,
        @Nullable String url,
        @Nullable GitHubCustomPropertyBaseSourceType sourceType,
        @Nullable GitHubCustomPropertyBaseValueType valueType,
        @Nullable Boolean required,
        @Nullable GitHubCustomPropertyBaseDefaultValue defaultValue,
        @Nullable String description,
        @Nullable List<String> allowedValues) {
    public GitHubCustomPropertyBase {
        allowedValues = ListUtils.copy(allowedValues);
    }
}
