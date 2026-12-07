package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubAutomationTagMembership(
        String automationId, List<String> tagIds, List<String> unavailableTagIds, String version) {
    public GitHubAutomationTagMembership {
        requireNonNull(automationId, "automationId");
        requireNonNull(tagIds, "tagIds");
        requireUniqueItems(tagIds, "tagIds");
        requireNonNull(unavailableTagIds, "unavailableTagIds");
        requireUniqueItems(unavailableTagIds, "unavailableTagIds");
        requireNonNull(version, "version");
    }
}
