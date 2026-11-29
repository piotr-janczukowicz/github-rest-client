package io.github.piotr_janczukowicz.github.api.collaborators;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubCollaboratorsApi {

    private final LazyValue<GitHubCollaboratorApi> collaborator;
    private final LazyValue<GitHubCollaboratorsInvitationsApi> invitations;

    public GitHubCollaboratorsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.collaborator = new LazyValue<>(() -> new GitHubCollaboratorApi(caller));
        this.invitations = new LazyValue<>(() -> new GitHubCollaboratorsInvitationsApi(caller));
    }

    public GitHubCollaboratorApi collaborator() {
        return collaborator.get();
    }

    public GitHubCollaboratorsInvitationsApi invitations() {
        return invitations.get();
    }
}
