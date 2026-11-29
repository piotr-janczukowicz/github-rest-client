package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubActivityApi {

    private final LazyValue<GitHubActivityEventsApi> events;
    private final LazyValue<GitHubActivityFeedsApi> feeds;
    private final LazyValue<GitHubActivityNotificationsApi> notifications;
    private final LazyValue<GitHubActivityStarringApi> starring;
    private final LazyValue<GitHubActivityWatchingApi> watching;

    public GitHubActivityApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.events = new LazyValue<>(() -> new GitHubActivityEventsApi(caller));
        this.feeds = new LazyValue<>(() -> new GitHubActivityFeedsApi(caller));
        this.notifications = new LazyValue<>(() -> new GitHubActivityNotificationsApi(caller));
        this.starring = new LazyValue<>(() -> new GitHubActivityStarringApi(caller));
        this.watching = new LazyValue<>(() -> new GitHubActivityWatchingApi(caller));
    }

    public GitHubActivityEventsApi events() {
        return events.get();
    }

    public GitHubActivityFeedsApi feeds() {
        return feeds.get();
    }

    public GitHubActivityNotificationsApi notifications() {
        return notifications.get();
    }

    public GitHubActivityStarringApi starring() {
        return starring.get();
    }

    public GitHubActivityWatchingApi watching() {
        return watching.get();
    }
}
