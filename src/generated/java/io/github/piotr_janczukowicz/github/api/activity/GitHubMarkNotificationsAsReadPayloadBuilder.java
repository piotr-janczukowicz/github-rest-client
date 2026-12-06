package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubMarkNotificationsAsReadPayloadBuilder {

    private Instant lastReadAt;
    private Boolean read;

    private GitHubMarkNotificationsAsReadPayloadBuilder() {}

    public static GitHubMarkNotificationsAsReadPayloadBuilder builder() {
        return new GitHubMarkNotificationsAsReadPayloadBuilder();
    }

    public static GitHubMarkNotificationsAsReadPayloadBuilder builder(final GitHubMarkNotificationsAsReadPayload from) {
        return new GitHubMarkNotificationsAsReadPayloadBuilder()
                .lastReadAt(from.lastReadAt())
                .read(from.read());
    }

    public GitHubMarkNotificationsAsReadPayloadBuilder lastReadAt(final Instant lastReadAt) {
        this.lastReadAt = lastReadAt;
        return this;
    }

    public GitHubMarkNotificationsAsReadPayloadBuilder read(final Boolean read) {
        this.read = read;
        return this;
    }

    public GitHubMarkNotificationsAsReadPayload build() {
        return new GitHubMarkNotificationsAsReadPayload(lastReadAt, read);
    }
}
