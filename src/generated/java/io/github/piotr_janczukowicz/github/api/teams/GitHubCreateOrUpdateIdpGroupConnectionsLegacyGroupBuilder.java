package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder {

    private String groupId;
    private String groupName;
    private String groupDescription;
    private String id;
    private String name;
    private String description;

    private GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder() {}

    public static GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder builder() {
        return new GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder();
    }

    public static GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder builder(final GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup from) {
        return new GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder()
                .groupId(from.groupId())
                .groupName(from.groupName())
                .groupDescription(from.groupDescription())
                .id(from.id())
                .name(from.name())
                .description(from.description());
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder groupDescription(final String groupDescription) {
        this.groupDescription = groupDescription;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup build() {
        return new GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup(groupId, groupName, groupDescription, id, name, description);
    }
}
