package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload(
        @Nullable List<String> organizations, @Nullable List<GitHubCodingAgentCustomProperty> customProperties) {
    public GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload {
        organizations = ListUtils.copy(organizations);
        customProperties = ListUtils.copy(customProperties);
    }
}
