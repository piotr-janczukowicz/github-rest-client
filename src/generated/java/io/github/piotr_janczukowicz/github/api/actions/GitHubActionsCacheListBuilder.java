package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsCacheListBuilder {

    private int totalCount;
    private List<GitHubActionsCache> actionsCaches;

    private GitHubActionsCacheListBuilder() {}

    public static GitHubActionsCacheListBuilder builder() {
        return new GitHubActionsCacheListBuilder();
    }

    public static GitHubActionsCacheListBuilder builder(final GitHubActionsCacheList from) {
        return new GitHubActionsCacheListBuilder()
                .totalCount(from.totalCount())
                .actionsCaches(from.actionsCaches());
    }

    public GitHubActionsCacheListBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsCacheListBuilder actionsCaches(final List<GitHubActionsCache> actionsCaches) {
        this.actionsCaches = actionsCaches;
        return this;
    }

    public GitHubActionsCacheList build() {
        return new GitHubActionsCacheList(totalCount, actionsCaches);
    }
}
