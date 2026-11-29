package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload(
        List<GitHubRepositoryExternalPropertyPayload> repositoryValues) {
    public GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload {
        repositoryValues =
                ListUtils.copyOf(requireSizeBetween(repositoryValues, 1, 100, "repositoryValues"), "repositoryValues");
    }
}
