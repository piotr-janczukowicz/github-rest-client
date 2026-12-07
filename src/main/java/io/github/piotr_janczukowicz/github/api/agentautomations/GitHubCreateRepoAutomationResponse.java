package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubCreateRepoAutomationResponse(
        String id,
        @Nullable List<String> tagIds,
        @Nullable List<String> unavailableTagIds,
        @Nullable String tagMembershipVersion,
        String name,
        @Nullable Boolean enabled,
        @Nullable GitHubAutomationType type,
        @Nullable Boolean requireActorWritePermission,
        @Nullable Boolean continuousHistory,
        @Nullable GitHubAutomationTriggers triggers,
        String prompt,
        @Nullable List<String> tools,
        @Nullable String model,
        @Nullable String reasoningEffort,
        Instant createdAt,
        Instant updatedAt,
        GitHubCreateRepoAutomationResponseCreatedBy createdBy) {
    public GitHubCreateRepoAutomationResponse {
        requireNonNull(id, "id");
        requireUniqueItems(tagIds, "tagIds");
        requireUniqueItems(unavailableTagIds, "unavailableTagIds");
        requireNonNull(name, "name");
        requireNonNull(prompt, "prompt");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(createdBy, "createdBy");
    }
}
