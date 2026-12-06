package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationCutoverPayloadBuilder {

    private Boolean force;

    private GitHubLiveMigrationCutoverPayloadBuilder() {}

    public static GitHubLiveMigrationCutoverPayloadBuilder builder() {
        return new GitHubLiveMigrationCutoverPayloadBuilder();
    }

    public static GitHubLiveMigrationCutoverPayloadBuilder builder(final GitHubLiveMigrationCutoverPayload from) {
        return new GitHubLiveMigrationCutoverPayloadBuilder()
                .force(from.force());
    }

    public GitHubLiveMigrationCutoverPayloadBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitHubLiveMigrationCutoverPayload build() {
        return new GitHubLiveMigrationCutoverPayload(force);
    }
}
