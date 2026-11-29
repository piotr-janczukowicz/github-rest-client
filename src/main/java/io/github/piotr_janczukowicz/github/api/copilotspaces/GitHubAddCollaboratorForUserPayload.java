package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubAddCollaboratorForUserPayload(
        GitHubCopilotSpaceActorType actorType, String actorIdentifier, GitHubCopilotSpaceCollaboratorRole role) {
    public GitHubAddCollaboratorForUserPayload {
        requireNonNull(actorType, "actorType");
        requireNonNull(actorIdentifier, "actorIdentifier");
        requireNonNull(role, "role");
    }
}
