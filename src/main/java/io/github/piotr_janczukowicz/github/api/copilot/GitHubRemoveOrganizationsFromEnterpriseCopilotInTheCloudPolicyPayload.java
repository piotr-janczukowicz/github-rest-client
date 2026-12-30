package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload(
        @Nullable List<String> organizations,
        @Nullable List<GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty> customProperties) {
    public GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload {
        if (organizations != null) {
            organizations = ListUtils.copyOf(requireNonEmpty(organizations, "organizations"), "organizations");
            for (final String item : organizations) {
                requireNonNull(item, "organizations item");
                requireMinLength(item, 1, "organizations item");
            }
        }
        customProperties = ListUtils.copy(requireSizeBetween(customProperties, 1, 100, "customProperties"));
        if (organizations == null && customProperties == null) {
            throw new IllegalArgumentException("at least one of organizations or customProperties is required");
        }
    }
}
