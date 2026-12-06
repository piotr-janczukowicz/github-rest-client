package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetRepositoryAccessDefaultLevelPayloadBuilder {

    private GitHubDependabotRepositoryAccessDefaultLevel defaultLevel;

    private GitHubSetRepositoryAccessDefaultLevelPayloadBuilder() {}

    public static GitHubSetRepositoryAccessDefaultLevelPayloadBuilder builder() {
        return new GitHubSetRepositoryAccessDefaultLevelPayloadBuilder();
    }

    public static GitHubSetRepositoryAccessDefaultLevelPayloadBuilder builder(final GitHubSetRepositoryAccessDefaultLevelPayload from) {
        return new GitHubSetRepositoryAccessDefaultLevelPayloadBuilder()
                .defaultLevel(from.defaultLevel());
    }

    public GitHubSetRepositoryAccessDefaultLevelPayloadBuilder defaultLevel(final GitHubDependabotRepositoryAccessDefaultLevel defaultLevel) {
        this.defaultLevel = defaultLevel;
        return this;
    }

    public GitHubSetRepositoryAccessDefaultLevelPayload build() {
        return new GitHubSetRepositoryAccessDefaultLevelPayload(defaultLevel);
    }
}
