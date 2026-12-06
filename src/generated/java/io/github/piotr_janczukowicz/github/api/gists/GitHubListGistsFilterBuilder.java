package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListGistsFilterBuilder {

    private Instant since;

    private GitHubListGistsFilterBuilder() {}

    public static GitHubListGistsFilterBuilder builder() {
        return new GitHubListGistsFilterBuilder();
    }

    public static GitHubListGistsFilterBuilder builder(final GitHubListGistsFilter from) {
        return new GitHubListGistsFilterBuilder()
                .since(from.since());
    }

    public GitHubListGistsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListGistsFilter build() {
        return new GitHubListGistsFilter(since);
    }
}
