package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListInstallationsFilterBuilder {

    private Instant since;
    private String outdated;

    private GitHubListInstallationsFilterBuilder() {}

    public static GitHubListInstallationsFilterBuilder builder() {
        return new GitHubListInstallationsFilterBuilder();
    }

    public static GitHubListInstallationsFilterBuilder builder(final GitHubListInstallationsFilter from) {
        return new GitHubListInstallationsFilterBuilder()
                .since(from.since())
                .outdated(from.outdated());
    }

    public GitHubListInstallationsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListInstallationsFilterBuilder outdated(final String outdated) {
        this.outdated = outdated;
        return this;
    }

    public GitHubListInstallationsFilter build() {
        return new GitHubListInstallationsFilter(since, outdated);
    }
}
