package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCopilotSpaceCollaboratorsPageBuilder {

    private List<GitHubCopilotSpaceCollaborator> collaborators;

    private GitHubCopilotSpaceCollaboratorsPageBuilder() {}

    public static GitHubCopilotSpaceCollaboratorsPageBuilder builder() {
        return new GitHubCopilotSpaceCollaboratorsPageBuilder();
    }

    public static GitHubCopilotSpaceCollaboratorsPageBuilder builder(final GitHubCopilotSpaceCollaboratorsPage from) {
        return new GitHubCopilotSpaceCollaboratorsPageBuilder()
                .collaborators(from.collaborators());
    }

    public GitHubCopilotSpaceCollaboratorsPageBuilder collaborators(final List<GitHubCopilotSpaceCollaborator> collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubCopilotSpaceCollaboratorsPage build() {
        return new GitHubCopilotSpaceCollaboratorsPage(collaborators);
    }
}
