package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListGistsForUserFilterBuilder {

    private Instant since;

    private GitHubListGistsForUserFilterBuilder() {}

    public static GitHubListGistsForUserFilterBuilder builder() {
        return new GitHubListGistsForUserFilterBuilder();
    }

    public static GitHubListGistsForUserFilterBuilder builder(final GitHubListGistsForUserFilter from) {
        return new GitHubListGistsForUserFilterBuilder()
                .since(from.since());
    }

    public GitHubListGistsForUserFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListGistsForUserFilter build() {
        return new GitHubListGistsForUserFilter(since);
    }
}
