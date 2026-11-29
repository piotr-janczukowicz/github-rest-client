package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyBatchItemPayload;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload(
        List<GitHubCustomPropertyBatchItemPayload> properties) {
    public GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload {
        properties = ListUtils.copyOf(requireSizeBetween(properties, 1, 100, "properties"), "properties");
    }
}
