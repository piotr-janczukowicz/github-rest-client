package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload(
        List<GitHubCustomPropertyValue> properties) {
    public GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload {
        properties = ListUtils.copyOf(properties, "properties");
    }
}
