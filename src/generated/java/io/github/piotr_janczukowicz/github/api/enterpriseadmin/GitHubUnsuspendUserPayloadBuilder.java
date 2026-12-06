package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnsuspendUserPayloadBuilder {

    private String reason;

    private GitHubUnsuspendUserPayloadBuilder() {}

    public static GitHubUnsuspendUserPayloadBuilder builder() {
        return new GitHubUnsuspendUserPayloadBuilder();
    }

    public static GitHubUnsuspendUserPayloadBuilder builder(final GitHubUnsuspendUserPayload from) {
        return new GitHubUnsuspendUserPayloadBuilder()
                .reason(from.reason());
    }

    public GitHubUnsuspendUserPayloadBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubUnsuspendUserPayload build() {
        return new GitHubUnsuspendUserPayload(reason);
    }
}
