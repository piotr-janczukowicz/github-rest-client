package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCopilotSpaceTeamCollaborator(
        GitHubCopilotSpaceTeamCollaboratorActorType actorType,
        GitHubCopilotSpaceCollaboratorRole role,
        long id,
        String nodeId,
        String name,
        String slug,
        GitHubCopilotSpaceTeamCollaboratorType type,
        @Nullable String description,
        @Nullable String privacy,
        @Nullable String notificationSetting,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String membersUrl,
        @Nullable String repositoriesUrl,
        @Nullable Long organizationId)
        implements GitHubCopilotSpaceCollaborator {
    public GitHubCopilotSpaceTeamCollaborator {
        requireNonNull(actorType, "actorType");
        requireNonNull(role, "role");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(slug, "slug");
        requireNonNull(type, "type");
    }
}
