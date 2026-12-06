package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubConcurrencyGroupBuilder {

    private String groupName;
    private String groupUrl;
    private int totalCount;
    private List<GitHubConcurrencyGroupMember> groupMembers;

    private GitHubConcurrencyGroupBuilder() {}

    public static GitHubConcurrencyGroupBuilder builder() {
        return new GitHubConcurrencyGroupBuilder();
    }

    public static GitHubConcurrencyGroupBuilder builder(final GitHubConcurrencyGroup from) {
        return new GitHubConcurrencyGroupBuilder()
                .groupName(from.groupName())
                .groupUrl(from.groupUrl())
                .totalCount(from.totalCount())
                .groupMembers(from.groupMembers());
    }

    public GitHubConcurrencyGroupBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubConcurrencyGroupBuilder groupUrl(final String groupUrl) {
        this.groupUrl = groupUrl;
        return this;
    }

    public GitHubConcurrencyGroupBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubConcurrencyGroupBuilder groupMembers(final List<GitHubConcurrencyGroupMember> groupMembers) {
        this.groupMembers = groupMembers;
        return this;
    }

    public GitHubConcurrencyGroup build() {
        return new GitHubConcurrencyGroup(groupName, groupUrl, totalCount, groupMembers);
    }
}
