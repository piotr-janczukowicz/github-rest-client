package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubExternalPropertiesCreateOrUpdateValuesPayload(
        List<String> repositoryNames, List<GitHubCustomPropertyValue> properties) {
    public GitHubExternalPropertiesCreateOrUpdateValuesPayload {
        repositoryNames =
                ListUtils.copyOf(requireSizeBetween(repositoryNames, 1, 30, "repositoryNames"), "repositoryNames");
        properties = ListUtils.copyOf(properties, "properties");
    }
}
