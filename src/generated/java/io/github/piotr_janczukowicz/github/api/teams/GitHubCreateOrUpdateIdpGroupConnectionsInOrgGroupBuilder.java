package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder {

    private String groupId;
    private String groupName;
    private String groupDescription;

    private GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder() {}

    public static GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder builder() {
        return new GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder();
    }

    public static GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder builder(final GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup from) {
        return new GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder()
                .groupId(from.groupId())
                .groupName(from.groupName())
                .groupDescription(from.groupDescription());
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder groupDescription(final String groupDescription) {
        this.groupDescription = groupDescription;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup build() {
        return new GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup(groupId, groupName, groupDescription);
    }
}
