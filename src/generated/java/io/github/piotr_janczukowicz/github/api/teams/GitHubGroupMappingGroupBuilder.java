package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGroupMappingGroupBuilder {

    private String groupId;
    private String groupName;
    private String groupDescription;
    private String status;
    private Instant syncedAt;

    private GitHubGroupMappingGroupBuilder() {}

    public static GitHubGroupMappingGroupBuilder builder() {
        return new GitHubGroupMappingGroupBuilder();
    }

    public static GitHubGroupMappingGroupBuilder builder(final GitHubGroupMappingGroup from) {
        return new GitHubGroupMappingGroupBuilder()
                .groupId(from.groupId())
                .groupName(from.groupName())
                .groupDescription(from.groupDescription())
                .status(from.status())
                .syncedAt(from.syncedAt());
    }

    public GitHubGroupMappingGroupBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubGroupMappingGroupBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubGroupMappingGroupBuilder groupDescription(final String groupDescription) {
        this.groupDescription = groupDescription;
        return this;
    }

    public GitHubGroupMappingGroupBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubGroupMappingGroupBuilder syncedAt(final Instant syncedAt) {
        this.syncedAt = syncedAt;
        return this;
    }

    public GitHubGroupMappingGroup build() {
        return new GitHubGroupMappingGroup(groupId, groupName, groupDescription, status, syncedAt);
    }
}
