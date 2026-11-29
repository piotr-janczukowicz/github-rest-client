package io.github.piotr_janczukowicz.github.api.copilotspaces;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubCopilotSpaceUserCollaborator.class, name = "User"),
    @JsonSubTypes.Type(value = GitHubCopilotSpaceTeamCollaborator.class, name = "Team")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "actor_type",
        visible = true,
        defaultImpl = GitHubCopilotSpaceCollaboratorUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubCopilotSpaceCollaborator
        permits GitHubCopilotSpaceUserCollaborator,
                GitHubCopilotSpaceTeamCollaborator,
                GitHubCopilotSpaceCollaboratorUnknown {}
