package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder {

    private Boolean all;
    private Boolean isDone;
    private Boolean participating;
    private Instant since;
    private Instant before;

    private GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder() {}

    public static GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder builder() {
        return new GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder();
    }

    public static GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder builder(final GitHubListRepoNotificationsForAuthenticatedUserFilter from) {
        return new GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder()
                .all(from.all())
                .isDone(from.isDone())
                .participating(from.participating())
                .since(from.since())
                .before(from.before());
    }

    public GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder all(final Boolean all) {
        this.all = all;
        return this;
    }

    public GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder isDone(final Boolean isDone) {
        this.isDone = isDone;
        return this;
    }

    public GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder participating(final Boolean participating) {
        this.participating = participating;
        return this;
    }

    public GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder before(final Instant before) {
        this.before = before;
        return this;
    }

    public GitHubListRepoNotificationsForAuthenticatedUserFilter build() {
        return new GitHubListRepoNotificationsForAuthenticatedUserFilter(all, isDone, participating, since, before);
    }
}
