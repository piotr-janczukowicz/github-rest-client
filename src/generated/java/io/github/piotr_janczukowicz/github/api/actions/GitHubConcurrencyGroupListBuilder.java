package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubConcurrencyGroupListBuilder {

    private int totalCount;
    private List<GitHubConcurrencyGroupListEntry> concurrencyGroups;

    private GitHubConcurrencyGroupListBuilder() {}

    public static GitHubConcurrencyGroupListBuilder builder() {
        return new GitHubConcurrencyGroupListBuilder();
    }

    public static GitHubConcurrencyGroupListBuilder builder(final GitHubConcurrencyGroupList from) {
        return new GitHubConcurrencyGroupListBuilder()
                .totalCount(from.totalCount())
                .concurrencyGroups(from.concurrencyGroups());
    }

    public GitHubConcurrencyGroupListBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubConcurrencyGroupListBuilder concurrencyGroups(final List<GitHubConcurrencyGroupListEntry> concurrencyGroups) {
        this.concurrencyGroups = concurrencyGroups;
        return this;
    }

    public GitHubConcurrencyGroupList build() {
        return new GitHubConcurrencyGroupList(totalCount, concurrencyGroups);
    }
}
