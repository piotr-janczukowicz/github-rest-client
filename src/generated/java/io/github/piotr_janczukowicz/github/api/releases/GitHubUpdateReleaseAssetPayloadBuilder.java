package io.github.piotr_janczukowicz.github.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateReleaseAssetPayloadBuilder {

    private String name;
    private String label;
    private String state;

    private GitHubUpdateReleaseAssetPayloadBuilder() {}

    public static GitHubUpdateReleaseAssetPayloadBuilder builder() {
        return new GitHubUpdateReleaseAssetPayloadBuilder();
    }

    public static GitHubUpdateReleaseAssetPayloadBuilder builder(final GitHubUpdateReleaseAssetPayload from) {
        return new GitHubUpdateReleaseAssetPayloadBuilder()
                .name(from.name())
                .label(from.label())
                .state(from.state());
    }

    public GitHubUpdateReleaseAssetPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateReleaseAssetPayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubUpdateReleaseAssetPayloadBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateReleaseAssetPayload build() {
        return new GitHubUpdateReleaseAssetPayload(name, label, state);
    }
}
