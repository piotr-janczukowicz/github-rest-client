package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetPrimaryEmailVisibilityPayloadBuilder {

    private GitHubEmailVisibility visibility;

    private GitHubSetPrimaryEmailVisibilityPayloadBuilder() {}

    public static GitHubSetPrimaryEmailVisibilityPayloadBuilder builder() {
        return new GitHubSetPrimaryEmailVisibilityPayloadBuilder();
    }

    public static GitHubSetPrimaryEmailVisibilityPayloadBuilder builder(final GitHubSetPrimaryEmailVisibilityPayload from) {
        return new GitHubSetPrimaryEmailVisibilityPayloadBuilder()
                .visibility(from.visibility());
    }

    public GitHubSetPrimaryEmailVisibilityPayloadBuilder visibility(final GitHubEmailVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubSetPrimaryEmailVisibilityPayload build() {
        return new GitHubSetPrimaryEmailVisibilityPayload(visibility);
    }
}
