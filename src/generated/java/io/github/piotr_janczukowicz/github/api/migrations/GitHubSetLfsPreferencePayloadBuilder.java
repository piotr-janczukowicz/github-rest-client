package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetLfsPreferencePayloadBuilder {

    private GitHubImportUseLfs useLfs;

    private GitHubSetLfsPreferencePayloadBuilder() {}

    public static GitHubSetLfsPreferencePayloadBuilder builder() {
        return new GitHubSetLfsPreferencePayloadBuilder();
    }

    public static GitHubSetLfsPreferencePayloadBuilder builder(final GitHubSetLfsPreferencePayload from) {
        return new GitHubSetLfsPreferencePayloadBuilder()
                .useLfs(from.useLfs());
    }

    public GitHubSetLfsPreferencePayloadBuilder useLfs(final GitHubImportUseLfs useLfs) {
        this.useLfs = useLfs;
        return this;
    }

    public GitHubSetLfsPreferencePayload build() {
        return new GitHubSetLfsPreferencePayload(useLfs);
    }
}
