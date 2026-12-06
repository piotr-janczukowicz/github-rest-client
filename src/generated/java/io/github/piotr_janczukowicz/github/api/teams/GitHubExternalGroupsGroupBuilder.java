package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubExternalGroupsGroupBuilder {

    private long groupId;
    private String groupName;
    private Instant updatedAt;

    private GitHubExternalGroupsGroupBuilder() {}

    public static GitHubExternalGroupsGroupBuilder builder() {
        return new GitHubExternalGroupsGroupBuilder();
    }

    public static GitHubExternalGroupsGroupBuilder builder(final GitHubExternalGroupsGroup from) {
        return new GitHubExternalGroupsGroupBuilder()
                .groupId(from.groupId())
                .groupName(from.groupName())
                .updatedAt(from.updatedAt());
    }

    public GitHubExternalGroupsGroupBuilder groupId(final long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubExternalGroupsGroupBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubExternalGroupsGroupBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubExternalGroupsGroup build() {
        return new GitHubExternalGroupsGroup(groupId, groupName, updatedAt);
    }
}
