package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubImmutableReleasesStatusBuilder {

    private boolean enabled;
    private boolean enforcedByOwner;

    private GitHubImmutableReleasesStatusBuilder() {}

    public static GitHubImmutableReleasesStatusBuilder builder() {
        return new GitHubImmutableReleasesStatusBuilder();
    }

    public static GitHubImmutableReleasesStatusBuilder builder(final GitHubImmutableReleasesStatus from) {
        return new GitHubImmutableReleasesStatusBuilder()
                .enabled(from.enabled())
                .enforcedByOwner(from.enforcedByOwner());
    }

    public GitHubImmutableReleasesStatusBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubImmutableReleasesStatusBuilder enforcedByOwner(final boolean enforcedByOwner) {
        this.enforcedByOwner = enforcedByOwner;
        return this;
    }

    public GitHubImmutableReleasesStatus build() {
        return new GitHubImmutableReleasesStatus(enabled, enforcedByOwner);
    }
}
