package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubConcurrencyGroupRunListBuilder {

    private int totalCount;
    private List<GitHubConcurrencyGroupRunListEntry> concurrencyGroups;

    private GitHubConcurrencyGroupRunListBuilder() {}

    public static GitHubConcurrencyGroupRunListBuilder builder() {
        return new GitHubConcurrencyGroupRunListBuilder();
    }

    public static GitHubConcurrencyGroupRunListBuilder builder(final GitHubConcurrencyGroupRunList from) {
        return new GitHubConcurrencyGroupRunListBuilder()
                .totalCount(from.totalCount())
                .concurrencyGroups(from.concurrencyGroups());
    }

    public GitHubConcurrencyGroupRunListBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubConcurrencyGroupRunListBuilder concurrencyGroups(final List<GitHubConcurrencyGroupRunListEntry> concurrencyGroups) {
        this.concurrencyGroups = concurrencyGroups;
        return this;
    }

    public GitHubConcurrencyGroupRunList build() {
        return new GitHubConcurrencyGroupRunList(totalCount, concurrencyGroups);
    }
}
