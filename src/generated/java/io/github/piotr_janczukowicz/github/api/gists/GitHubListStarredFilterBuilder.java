package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListStarredFilterBuilder {

    private Instant since;

    private GitHubListStarredFilterBuilder() {}

    public static GitHubListStarredFilterBuilder builder() {
        return new GitHubListStarredFilterBuilder();
    }

    public static GitHubListStarredFilterBuilder builder(final GitHubListStarredFilter from) {
        return new GitHubListStarredFilterBuilder()
                .since(from.since());
    }

    public GitHubListStarredFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListStarredFilter build() {
        return new GitHubListStarredFilter(since);
    }
}
