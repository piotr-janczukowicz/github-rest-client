package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListNotificationsForAuthenticatedUserFilterBuilder {

    private Boolean all;
    private Boolean isDone;
    private Boolean participating;
    private Instant since;
    private Instant before;

    private GitHubListNotificationsForAuthenticatedUserFilterBuilder() {}

    public static GitHubListNotificationsForAuthenticatedUserFilterBuilder builder() {
        return new GitHubListNotificationsForAuthenticatedUserFilterBuilder();
    }

    public static GitHubListNotificationsForAuthenticatedUserFilterBuilder builder(final GitHubListNotificationsForAuthenticatedUserFilter from) {
        return new GitHubListNotificationsForAuthenticatedUserFilterBuilder()
                .all(from.all())
                .isDone(from.isDone())
                .participating(from.participating())
                .since(from.since())
                .before(from.before());
    }

    public GitHubListNotificationsForAuthenticatedUserFilterBuilder all(final Boolean all) {
        this.all = all;
        return this;
    }

    public GitHubListNotificationsForAuthenticatedUserFilterBuilder isDone(final Boolean isDone) {
        this.isDone = isDone;
        return this;
    }

    public GitHubListNotificationsForAuthenticatedUserFilterBuilder participating(final Boolean participating) {
        this.participating = participating;
        return this;
    }

    public GitHubListNotificationsForAuthenticatedUserFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListNotificationsForAuthenticatedUserFilterBuilder before(final Instant before) {
        this.before = before;
        return this;
    }

    public GitHubListNotificationsForAuthenticatedUserFilter build() {
        return new GitHubListNotificationsForAuthenticatedUserFilter(all, isDone, participating, since, before);
    }
}
