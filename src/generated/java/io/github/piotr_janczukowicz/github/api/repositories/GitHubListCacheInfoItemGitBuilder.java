package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListCacheInfoItemGitBuilder {

    private GitHubListCacheInfoItemGitSyncStatus syncStatus;
    private Instant lastSync;

    private GitHubListCacheInfoItemGitBuilder() {}

    public static GitHubListCacheInfoItemGitBuilder builder() {
        return new GitHubListCacheInfoItemGitBuilder();
    }

    public static GitHubListCacheInfoItemGitBuilder builder(final GitHubListCacheInfoItemGit from) {
        return new GitHubListCacheInfoItemGitBuilder()
                .syncStatus(from.syncStatus())
                .lastSync(from.lastSync());
    }

    public GitHubListCacheInfoItemGitBuilder syncStatus(final GitHubListCacheInfoItemGitSyncStatus syncStatus) {
        this.syncStatus = syncStatus;
        return this;
    }

    public GitHubListCacheInfoItemGitBuilder lastSync(final Instant lastSync) {
        this.lastSync = lastSync;
        return this;
    }

    public GitHubListCacheInfoItemGit build() {
        return new GitHubListCacheInfoItemGit(syncStatus, lastSync);
    }
}
