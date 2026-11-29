package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyBatchItemPayload;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateOrUpdateOrganizationDefinitionsPayload(
        List<GitHubCustomPropertyBatchItemPayload> properties) {
    public GitHubCreateOrUpdateOrganizationDefinitionsPayload {
        properties = ListUtils.copyOf(requireSizeBetween(properties, 1, 100, "properties"), "properties");
    }
}
