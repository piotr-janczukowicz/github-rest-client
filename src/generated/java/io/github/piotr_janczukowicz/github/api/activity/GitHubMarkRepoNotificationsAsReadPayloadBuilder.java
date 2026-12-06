package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubMarkRepoNotificationsAsReadPayloadBuilder {

    private Instant lastReadAt;

    private GitHubMarkRepoNotificationsAsReadPayloadBuilder() {}

    public static GitHubMarkRepoNotificationsAsReadPayloadBuilder builder() {
        return new GitHubMarkRepoNotificationsAsReadPayloadBuilder();
    }

    public static GitHubMarkRepoNotificationsAsReadPayloadBuilder builder(final GitHubMarkRepoNotificationsAsReadPayload from) {
        return new GitHubMarkRepoNotificationsAsReadPayloadBuilder()
                .lastReadAt(from.lastReadAt());
    }

    public GitHubMarkRepoNotificationsAsReadPayloadBuilder lastReadAt(final Instant lastReadAt) {
        this.lastReadAt = lastReadAt;
        return this;
    }

    public GitHubMarkRepoNotificationsAsReadPayload build() {
        return new GitHubMarkRepoNotificationsAsReadPayload(lastReadAt);
    }
}
