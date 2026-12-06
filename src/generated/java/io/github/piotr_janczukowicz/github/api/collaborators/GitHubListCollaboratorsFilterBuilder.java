package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListCollaboratorsFilterBuilder {

    private GitHubCollaboratorAffiliation affiliation;
    private GitHubCollaboratorPermission permission;

    private GitHubListCollaboratorsFilterBuilder() {}

    public static GitHubListCollaboratorsFilterBuilder builder() {
        return new GitHubListCollaboratorsFilterBuilder();
    }

    public static GitHubListCollaboratorsFilterBuilder builder(final GitHubListCollaboratorsFilter from) {
        return new GitHubListCollaboratorsFilterBuilder()
                .affiliation(from.affiliation())
                .permission(from.permission());
    }

    public GitHubListCollaboratorsFilterBuilder affiliation(final GitHubCollaboratorAffiliation affiliation) {
        this.affiliation = affiliation;
        return this;
    }

    public GitHubListCollaboratorsFilterBuilder permission(final GitHubCollaboratorPermission permission) {
        this.permission = permission;
        return this;
    }

    public GitHubListCollaboratorsFilter build() {
        return new GitHubListCollaboratorsFilter(affiliation, permission);
    }
}
