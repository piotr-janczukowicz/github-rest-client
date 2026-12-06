package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListPublicGistsFilterBuilder {

    private Instant since;

    private GitHubListPublicGistsFilterBuilder() {}

    public static GitHubListPublicGistsFilterBuilder builder() {
        return new GitHubListPublicGistsFilterBuilder();
    }

    public static GitHubListPublicGistsFilterBuilder builder(final GitHubListPublicGistsFilter from) {
        return new GitHubListPublicGistsFilterBuilder()
                .since(from.since());
    }

    public GitHubListPublicGistsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListPublicGistsFilter build() {
        return new GitHubListPublicGistsFilter(since);
    }
}
