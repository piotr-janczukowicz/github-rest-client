package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSuspendUserPayloadBuilder {

    private String reason;

    private GitHubSuspendUserPayloadBuilder() {}

    public static GitHubSuspendUserPayloadBuilder builder() {
        return new GitHubSuspendUserPayloadBuilder();
    }

    public static GitHubSuspendUserPayloadBuilder builder(final GitHubSuspendUserPayload from) {
        return new GitHubSuspendUserPayloadBuilder()
                .reason(from.reason());
    }

    public GitHubSuspendUserPayloadBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubSuspendUserPayload build() {
        return new GitHubSuspendUserPayload(reason);
    }
}
