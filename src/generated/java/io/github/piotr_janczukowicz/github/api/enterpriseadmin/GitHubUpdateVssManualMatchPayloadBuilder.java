package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateVssManualMatchPayloadBuilder {

    private String userIdentifier;

    private GitHubUpdateVssManualMatchPayloadBuilder() {}

    public static GitHubUpdateVssManualMatchPayloadBuilder builder() {
        return new GitHubUpdateVssManualMatchPayloadBuilder();
    }

    public static GitHubUpdateVssManualMatchPayloadBuilder builder(final GitHubUpdateVssManualMatchPayload from) {
        return new GitHubUpdateVssManualMatchPayloadBuilder()
                .userIdentifier(from.userIdentifier());
    }

    public GitHubUpdateVssManualMatchPayloadBuilder userIdentifier(final String userIdentifier) {
        this.userIdentifier = userIdentifier;
        return this;
    }

    public GitHubUpdateVssManualMatchPayload build() {
        return new GitHubUpdateVssManualMatchPayload(userIdentifier);
    }
}
