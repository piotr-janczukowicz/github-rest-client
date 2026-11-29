package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
@Deprecated
public record GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup(
        String groupId,
        String groupName,
        String groupDescription,
        @Nullable String id,
        @Nullable String name,
        @Nullable String description) {
    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup {
        requireNonNull(groupId, "groupId");
        requireNonNull(groupName, "groupName");
        requireNonNull(groupDescription, "groupDescription");
    }
}
