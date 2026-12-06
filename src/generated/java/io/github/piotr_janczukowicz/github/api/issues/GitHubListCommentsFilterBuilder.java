package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListCommentsFilterBuilder {

    private Instant since;

    private GitHubListCommentsFilterBuilder() {}

    public static GitHubListCommentsFilterBuilder builder() {
        return new GitHubListCommentsFilterBuilder();
    }

    public static GitHubListCommentsFilterBuilder builder(final GitHubListCommentsFilter from) {
        return new GitHubListCommentsFilterBuilder()
                .since(from.since());
    }

    public GitHubListCommentsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListCommentsFilter build() {
        return new GitHubListCommentsFilter(since);
    }
}
