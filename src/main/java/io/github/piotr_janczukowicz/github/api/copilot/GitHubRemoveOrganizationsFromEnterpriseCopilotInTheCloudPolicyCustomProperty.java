package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty(
        String propertyName, List<String> values) {
    public GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty {
        requireNonNull(propertyName, "propertyName");
        requireMinLength(propertyName, 1, "propertyName");
        values = ListUtils.copyOf(requireSizeBetween(values, 1, 200, "values"), "values");
        for (final String item : values) {
            requireNonNull(item, "values item");
            requireMinLength(item, 1, "values item");
        }
    }
}
