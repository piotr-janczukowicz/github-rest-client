package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubExternalGroupBuilder {

    private long groupId;
    private String groupName;
    private Instant updatedAt;
    private List<GitHubExternalGroupTeam> teams;
    private List<GitHubExternalGroupMember> members;

    private GitHubExternalGroupBuilder() {}

    public static GitHubExternalGroupBuilder builder() {
        return new GitHubExternalGroupBuilder();
    }

    public static GitHubExternalGroupBuilder builder(final GitHubExternalGroup from) {
        return new GitHubExternalGroupBuilder()
                .groupId(from.groupId())
                .groupName(from.groupName())
                .updatedAt(from.updatedAt())
                .teams(from.teams())
                .members(from.members());
    }

    public GitHubExternalGroupBuilder groupId(final long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubExternalGroupBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubExternalGroupBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubExternalGroupBuilder teams(final List<GitHubExternalGroupTeam> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubExternalGroupBuilder members(final List<GitHubExternalGroupMember> members) {
        this.members = members;
        return this;
    }

    public GitHubExternalGroup build() {
        return new GitHubExternalGroup(groupId, groupName, updatedAt, teams, members);
    }
}
