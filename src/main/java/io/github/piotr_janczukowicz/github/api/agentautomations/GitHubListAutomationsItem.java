package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListAutomationsItem(
        @Nullable List<String> tools,
        String id,
        GitHubListAutomationsItemRepository repository,
        String name,
        @Nullable Boolean enabled,
        @Nullable GitHubAutomationType type,
        @Nullable Boolean requireActorWritePermission,
        @Nullable String model,
        @Nullable String reasoningEffort,
        @Nullable GitHubAutomationTriggers triggers,
        Instant createdAt,
        Instant updatedAt,
        GitHubListAutomationsItemCreatedBy createdBy) {
    public GitHubListAutomationsItem {
        requireNonNull(id, "id");
        requireNonNull(repository, "repository");
        requireNonNull(name, "name");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(createdBy, "createdBy");
    }
}
