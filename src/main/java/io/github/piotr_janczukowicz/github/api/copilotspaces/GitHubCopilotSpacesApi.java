package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubCopilotSpacesApi {

    private final LazyValue<GitHubCopilotSpacesCollaboratorsApi> collaborators;
    private final LazyValue<GitHubCopilotSpaceApi> copilotSpace;
    private final LazyValue<GitHubCopilotSpacesResourcesApi> resources;

    public GitHubCopilotSpacesApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.collaborators = new LazyValue<>(() -> new GitHubCopilotSpacesCollaboratorsApi(caller));
        this.copilotSpace = new LazyValue<>(() -> new GitHubCopilotSpaceApi(caller));
        this.resources = new LazyValue<>(() -> new GitHubCopilotSpacesResourcesApi(caller));
    }

    public GitHubCopilotSpacesCollaboratorsApi collaborators() {
        return collaborators.get();
    }

    public GitHubCopilotSpaceApi copilotSpace() {
        return copilotSpace.get();
    }

    public GitHubCopilotSpacesResourcesApi resources() {
        return resources.get();
    }
}
