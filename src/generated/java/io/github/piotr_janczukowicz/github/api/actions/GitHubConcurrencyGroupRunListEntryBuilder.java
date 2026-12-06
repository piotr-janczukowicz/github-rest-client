package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubConcurrencyGroupRunListEntryBuilder {

    private String groupName;
    private String groupUrl;
    private List<GitHubConcurrencyGroupRunMember> groupMembers;

    private GitHubConcurrencyGroupRunListEntryBuilder() {}

    public static GitHubConcurrencyGroupRunListEntryBuilder builder() {
        return new GitHubConcurrencyGroupRunListEntryBuilder();
    }

    public static GitHubConcurrencyGroupRunListEntryBuilder builder(final GitHubConcurrencyGroupRunListEntry from) {
        return new GitHubConcurrencyGroupRunListEntryBuilder()
                .groupName(from.groupName())
                .groupUrl(from.groupUrl())
                .groupMembers(from.groupMembers());
    }

    public GitHubConcurrencyGroupRunListEntryBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubConcurrencyGroupRunListEntryBuilder groupUrl(final String groupUrl) {
        this.groupUrl = groupUrl;
        return this;
    }

    public GitHubConcurrencyGroupRunListEntryBuilder groupMembers(final List<GitHubConcurrencyGroupRunMember> groupMembers) {
        this.groupMembers = groupMembers;
        return this;
    }

    public GitHubConcurrencyGroupRunListEntry build() {
        return new GitHubConcurrencyGroupRunListEntry(groupName, groupUrl, groupMembers);
    }
}
